package net.codeJava;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class BookManager {
    static EntityManagerFactory factory;
    static EntityManager entityManager;

    public static void main(String[] args) {
        begin();
        addFiveBookNamedQuery();
        end();
    }

    private static void addFiveBookNamedQuery() { // static ajouté
        try {
            entityManager.getTransaction().begin();
            int ligneAjoutees = entityManager.createNamedQuery("Book.insertBook")
                    .executeUpdate();
            System.out.println("Le nombre des lignes ajoutées : " + ligneAjoutees);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    private static void updateExpensiveBookJpql() {
        try {
            // DÉBUT de la transaction
            entityManager.getTransaction().begin();

            int nombreLivresModifies = entityManager.createQuery(
                            "UPDATE Book b SET b.price = b.price * 1.05 WHERE b.price > 50")
                    .executeUpdate();

            // COMMIT de la transaction
            entityManager.getTransaction().commit();

            System.out.println(nombreLivresModifies + " livres de plus de 50€ ont été augmentés de 5%");
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }


    private static void updateExpensiveBookNamedQuery() {
        try {
            entityManager.getTransaction().begin();
            int ligneModifiees = entityManager.createNamedQuery("Book.updatePrix")
                    .executeUpdate();
            System.out.println("Le nombre des lignes modifiées : " + ligneModifiees);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }


    private static void begin() {
        factory = Persistence.createEntityManagerFactory("BookUnit");
        entityManager = factory.createEntityManager();
    }

    private static void end() {
        if (entityManager != null && entityManager.isOpen()) {
            entityManager.close();
        }
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}