package net.codejava;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class BooksManager {
    static EntityManagerFactory factory;
    static EntityManager entityManager;

    public static void main(String[] args){
        begin();
        update();
        end();
    }

    private static void begin(){
        factory= Persistence.createEntityManagerFactory("BookUnit");
        entityManager=factory.createEntityManager();
        entityManager.getTransaction().begin();
    }
    private static void create(){
        Book newBook=new Book();
        newBook.setTitle("thinking in Java");
        newBook.setAuteur("bruce");
        newBook.setPrice(37);
        entityManager.persist(newBook);
    }

    private static void update(){
        Book existBook=new Book();
        existBook.setBookId(2);
        existBook.setTitle("Effective java v2");
        existBook.setAuteur("Joshua Bloch");
        existBook.setPrice(22);

        entityManager.merge(existBook);

    }
    private static void end(){
        entityManager.getTransaction().commit();
        entityManager.close();
        factory.close();
    }
}
