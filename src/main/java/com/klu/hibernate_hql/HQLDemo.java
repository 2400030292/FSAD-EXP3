package com.klu.hibernate_hql;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory =
            new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
     // INSERT SAMPLE DATA USING HIBERNATE

        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setDescription("Electronics");
        p1.setPrice(50000);
        p1.setQuantity(5);
        session.save(p1);

        Product p2 = new Product();
        p2.setName("Mobile");
        p2.setDescription("Electronics");
        p2.setPrice(20000);
        p2.setQuantity(10);
        session.save(p2);

        Product p3 = new Product();
        p3.setName("Headphones");
        p3.setDescription("Accessories");
        p3.setPrice(3000);
        p3.setQuantity(1);
        session.save(p3);

        // SELECT ALL
        Query<Product> q1 =
            session.createQuery("from Product", Product.class);
        List<Product> list = q1.list();

        for (Product p : list) {
            System.out.println(
                p.getId() + " " + p.getName() + " " + p.getPrice());
        }

        // SELECT with CONDITION
        Query<Product> q2 =
            session.createQuery(
                "from Product where price > 30000", Product.class);
        List<Product> costly = q2.list();

        System.out.println("Costly Products:");
        for (Product p : costly) {
            System.out.println(p.getName());
        }

        // UPDATE using HQL
        Query q3 =
            session.createQuery(
                "update Product set price = price + 500");
        q3.executeUpdate();

        // DELETE using HQL
        Query q4 =
            session.createQuery(
                "delete from Product where quantity < 2");
        q4.executeUpdate();

        tx.commit();
        session.close();
        factory.close();
    }
}
