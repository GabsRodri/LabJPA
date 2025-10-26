package com.example.services;

import com.example.models.Competitor;
import com.example.models.CompetitorDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.json.JSONObject;
import java.util.List;
import jakarta.ejb.Stateless;

@Stateless
@Path("/competitors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CompetitorService {

    @PersistenceContext(unitName = "CompetitorsPU")
    private EntityManager entityManager;

    // 🟢 GET: listar todos los competidores
    @GET
    @Path("/get")
    public Response getAll() {
        List<Competitor> list = entityManager
                .createQuery("SELECT c FROM Competitor c ORDER BY c.surname ASC", Competitor.class)
                .getResultList();
        return Response.ok(list).build();
    }

    // 🟢 POST: agregar nuevo competidor
    @POST
    @Path("/add")
    public Response add(CompetitorDTO dto) {
        JSONObject rta = new JSONObject();
        Competitor c = new Competitor(
                dto.getName(),
                dto.getSurname(),
                dto.getAge(),
                dto.getTelephone(),
                dto.getCellphone(),
                dto.getAddress(),
                dto.getCity(),
                dto.getCountry(),
                false
        );
        c.setPassword(dto.getPassword());

        try {
            // Con JTA, solo persistir, el contenedor maneja la transacción
            entityManager.persist(c);
            rta.put("competitor_id", c.getId());
        } catch (Exception e) {
            e.printStackTrace();
            rta.put("error", e.getMessage());
        }

        return Response.ok(rta.toString()).build();
    }

    // 🟡 POST: login básico
    @POST
    @Path("/login")
    public Response login(CompetitorDTO dto) {
        JSONObject rta = new JSONObject();
        try {
            Query q = entityManager.createQuery(
                    "SELECT c FROM Competitor c WHERE c.name = :name AND c.password = :password", Competitor.class
            );
            q.setParameter("name", dto.getName());
            q.setParameter("password", dto.getPassword());

            List<Competitor> result = q.getResultList();
            if (!result.isEmpty()) {
                Competitor user = result.get(0);
                rta.put("login", "success");
                rta.put("competitor_id", user.getId());
                rta.put("name", user.getName());
            } else {
                rta.put("login", "failed");
            }
        } catch (Exception e) {
            e.printStackTrace();
            rta.put("error", e.getMessage());
        }

        return Response.ok(rta.toString()).build();
    }
}
