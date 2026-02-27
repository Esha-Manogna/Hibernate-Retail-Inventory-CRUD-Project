package klh.edu.Lab3HibernateCRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // 1. Load configuration and build session factory
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Product.class);
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // 2. Insert products
            Product p1 = new Product("Pen", "Blue ink pen", 10.0, 100);
            Product p2 = new Product("Notebook", "200 pages notebook", 50.0, 50);
            Product p3 = new Product("Bottle", "Water bottle", 300.0, 10);
            Product p4 = new Product("Mouse", "Wireless mouse", 500.0, 20);
            Product p5 = new Product("Keyboard", "Mechanical keyboard", 700.0, 15);
            Product p6 = new Product("Bag", "Laptop backpack", 1200.0, 5);

            session.persist(p1);
            session.persist(p2);
            session.persist(p3);
            session.persist(p4);
            session.persist(p5);
            session.persist(p6);

            tx.commit();

            // 3. Sort ascending by price
            List<Product> ascList = session.createQuery("FROM Product ORDER BY price ASC", Product.class).list();
            System.out.println("\nPrice Ascending:");
            for (Product p : ascList) {
                System.out.println(p.getName() + " " + p.getPrice());
            }

            // 4. Sort descending by price
            List<Product> descList = session.createQuery("FROM Product ORDER BY price DESC", Product.class).list();
            System.out.println("\nPrice Descending:");
            for (Product p : descList) {
                System.out.println(p.getName() + " " + p.getPrice());
            }

            // 5. Count total products
            Long totalProducts = session.createQuery("SELECT COUNT(p.id) FROM Product p", Long.class).uniqueResult();
            System.out.println("\nTotal Products: " + totalProducts);

            // 6. Min and Max price
         // 6. Min and Max price
            Object[] minMax = (Object[]) session.createQuery("SELECT MIN(p.price), MAX(p.price) FROM Product p").getSingleResult();
            System.out.println("Min Price: " + minMax[0]);
            System.out.println("Max Price: " + minMax[1]);
            // 7. Products containing 'o' in name
            List<Product> containsO = session.createQuery("FROM Product p WHERE p.name LIKE '%o%'", Product.class).list();
            System.out.println("\nProducts containing 'o':");
            for (Product p : containsO) {
                System.out.println(p.getName());
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}