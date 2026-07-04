package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.model.internal.InvalidNamedEntityGraphParameterException;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Allean a1 = new Allean();
        a1.setId(1);
        a1.setName("Srijon");
        a1.setScore(56);

        Configuration config = new Configuration();
        config.addAnnotatedClass(com.hibernate.Allean.class);
        config.configure();

        SessionFactory sf = config.buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

        //To store data inside database
        session.persist(a1);

        //To fetch data from database
        Allean a2 = session.find(Allean.class,1);
        System.out.println(a2);

        //Update the values inside database
        session.merge(a1);

        //Delete the data from the database
        Allean a3 = session.find(Allean.class,1);
        session.remove(a3);

        transaction.commit();

        session.close();
        sf.close();
    }
}
