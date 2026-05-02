package com.klef.fsad.exam.model.HQL;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klef.fsad.exam.Util.HibernateUtil;
import com.klef.fsad.exam.model.Delivery;

public class Insert
{
    public static void main(String[] args)
    {
        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Delivery d = new Delivery();

        d.setId(102);
        d.setName("Food Delivery");
        d.setDate(new Date());
        d.setStatus("Delivered");

        session.save(d);

        tx.commit();

        System.out.println("Record Inserted Successfully");

        session.close();
    }
}	