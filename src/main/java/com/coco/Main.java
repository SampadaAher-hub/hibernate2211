package com.coco;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Student A1 = new Student();
        A1.setSID(107);
        A1.setName("anay");
        A1.setTech("redhat");

        /// create address object
        Address ad =new Address();
        ad.setStreet("Street1");
        ad.setCity("Mumbai");
        ad.isOpen(false);
         ad.setAdddate(new Date());
         ad.setX(123.345);

        // hey hibernate save with A1 object
        Configuration config = new Configuration();
        config.addAnnotatedClass(com.coco.Student.class);
        config.configure();
        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction= session.beginTransaction();
        session.persist(A1);
        session.persist(ad);
        transaction.commit();
        session.close();
        factory.close();

    }
}