package com.coco;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Student A1 = new Student();
        A1.setSID(105);
        A1.setName("rahul");
        A1.setTech("jet");

        // hey hibernate save with A1 object
        Configuration config = new Configuration();
        config.addAnnotatedClass(com.coco.Student.class);
        config.configure();
        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction= session.beginTransaction();
        session.persist(A1);
        transaction.commit();
        session.close();
        factory.close();

    }
}