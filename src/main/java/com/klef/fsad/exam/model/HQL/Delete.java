package com.klef.fsad.exam.model.HQL;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klef.fsad.exam.Util.HibernateUtil;

public class Delete
{
    public static void main(String[] args)
    {
        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Query q = session.createQuery(
                "delete from Delivery where id=?0");

        q.setParameter(0, 101);

        int n = q.executeUpdate();

        tx.commit();

        System.out.println(n + " Record Deleted");

        session.close();
    }
}