package com.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Maneja la creación y cierre del EntityManagerFactory (singleton).
 */
public class PersistenceManager {

    public static final boolean DEBUG = true;
    private static final PersistenceManager singleton = new PersistenceManager();
    private EntityManagerFactory emf;

    private PersistenceManager() {
    }

    public static PersistenceManager getInstance() {
        return singleton;
    }

    public EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            createEntityManagerFactory();
        }
        return emf;
    }

    public void closeEntityManagerFactory() {
        if (emf != null) {
            emf.close();
            emf = null;
            if (DEBUG) {
                System.out.println("Persistence finished at " + new java.util.Date());
            }
        }
    }

    private void createEntityManagerFactory() {
        this.emf = Persistence.createEntityManagerFactory("CompetitorsPU");
        if (DEBUG) {
            System.out.println("Persistence started at " + new java.util.Date());
        }
    }
}
