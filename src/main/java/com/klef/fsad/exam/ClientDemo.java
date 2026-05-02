package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Load Configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Payment.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT OPERATION
        Transaction tx1 = session.beginTransaction();

        Payment p = new Payment("Deekshita", new Date(), "SUCCESS", 2500.0);
        session.persist(p);

        tx1.commit();
        System.out.println("Record Inserted Successfully");

        // DELETE USING HQL (Hibernate 6 Correct Way)
        Transaction tx2 = session.beginTransaction();

        int deleteId = p.getId();

        String hql = "DELETE FROM Payment WHERE id = :pid";

        MutationQuery query = session.createMutationQuery(hql);
        query.setParameter("pid", deleteId);

        int rows = query.executeUpdate();

        tx2.commit();
        System.out.println(rows + " Record Deleted Successfully");

        session.close();
        sf.close();
    }
}