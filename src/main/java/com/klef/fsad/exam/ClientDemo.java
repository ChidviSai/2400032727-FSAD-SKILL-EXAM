package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{

    public static void main(String[] args) 
    {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Delivery d = new Delivery();
        d.setName("Mobile Delivery");
        d.setDate("10-03-2026");
        d.setStatus("Delivered");
        d.setAddress("Hyderabad");
        d.setAmount(25000);

        session.save(d);

        System.out.println("Record Inserted Successfully");

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        String hql = "delete from Delivery where id=?0";

        Query q = session.createQuery(hql);
        q.setParameter(0,1);

        int result = q.executeUpdate();

        System.out.println(result + " Record Deleted");

        tx2.commit();

        session.close();
        sf.close();

    }

}