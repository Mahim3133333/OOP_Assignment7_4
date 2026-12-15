package datasource;

import jakarta.persistence.*;

import java.util.HashMap;
import java.util.Map;

public class MariaDbJpaConnection {

    private static EntityManagerFactory emf = null;

    public static EntityManager getEntityManager() {

        if (emf == null) {

            String password = System.getenv("DB_PASSWORD");

            if (password == null || password.isEmpty()) {
                throw new PersistenceException(
                        "Database password is missing.");
            }

            Map<String, String> properties = new HashMap<>();

            properties.put(
                    "jakarta.persistence.jdbc.password",
                    password);

            emf = Persistence.createEntityManagerFactory(
                    "CurrencyMariaDbUnit", properties);
        }

        return emf.createEntityManager();
    }

    public static void terminate() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            emf = null;
        }
    }
}