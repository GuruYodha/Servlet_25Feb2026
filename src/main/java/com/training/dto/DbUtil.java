package com.training.dto;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class DbUtil {

    private static EntityManagerFactory emf;

    static {
        emf = Persistence.createEntityManagerFactory("LoginPU");
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
