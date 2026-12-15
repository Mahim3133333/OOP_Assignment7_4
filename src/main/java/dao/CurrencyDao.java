package dao;

import datasource.MariaDbJpaConnection;
import entity.Currency;
import jakarta.persistence.*;

import java.util.List;

public class CurrencyDao {

    public List<Currency> findAll() {

        EntityManager em = MariaDbJpaConnection.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT c FROM Currency c",
                    Currency.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Currency find(String abbreviation) {

        EntityManager em = MariaDbJpaConnection.getEntityManager();

        try {
            return em.find(Currency.class, abbreviation);
        } finally {
            em.close();
        }
    }

    public void persist(Currency currency) {

        EntityManager em = MariaDbJpaConnection.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(currency);
            em.getTransaction().commit();

        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;

        } finally {
            em.close();
        }
    }
}