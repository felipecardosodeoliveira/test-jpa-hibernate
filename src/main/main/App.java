import main.entities.People;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App {
    public static void main(String[] args) {
//        People p1 = new People("Carlos 1", "carlos1@gmail.com");
//        People p2 = new People("Carlos 2", "carlos2@gmail.com");
//        People p3 = new People("Carlos 3", "carlos3@gmail.com");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("test-jpa");
        EntityManager em = emf.createEntityManager();

//        em.getTransaction().begin();
//        em.persist(p1);
//        em.persist(p2);
//        em.persist(p3);
//
//        System.out.println(p1);
//        System.out.println(p1);
//        System.out.println(p1);
//        em.getTransaction().commit();


        People p1 = em.find(People.class, 2);
        System.out.println(p1);
        em.clear();
        emf.close();
    }
}
