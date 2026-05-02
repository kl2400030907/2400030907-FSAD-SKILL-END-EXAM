package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("com/klef/fsad/exam/hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        insertMultiple(session);

  
        session.close();
        sf.close();
    }
    public static void insertMultiple(Session session)
    {
        Transaction tx = session.beginTransaction();

        Library l1 = new Library();
        l1.setName("Java");
        l1.setDescription("Core Java");
        l1.setDate("2026-05-02");
        l1.setStatus("Available");

        Library l2 = new Library();
        l2.setName("Python");
        l2.setDescription("Python Basics");
        l2.setDate("2026-05-02");
        l2.setStatus("Available");

        session.save(l1);
        session.save(l2);

        System.out.println("Multiple Records Inserted!");

        tx.commit();
    }
    public static void deleteById(Session session, int id)
    {
        Transaction tx = session.beginTransaction();

        String hql = "delete from Library where id=?1";
        Query query = session.createQuery(hql);

        query.setParameter(1, id);

        int rows = query.executeUpdate();

        System.out.println(rows + " record deleted!");

        tx.commit();
    }
}