package com.example.MVCHiber;

import com.example.MVCHiber.Hibernate.HibernateUtil;
import com.example.MVCHiber.model.Writer;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class CacheTest {
    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();

        try(Session session = factory.openSession()) {
            session.beginTransaction();


            System.out.println("Грузим врайтера 1");
            Writer w1 = session.get(Writer.class, 1L);
            System.out.println("writer 1" + w1.getFirstName());

            System.out.println("Повторно грузим из кеша writer 1");
            Writer w2 = session.get(Writer.class, 1L);
            System.out.println("writer 1  берем еще раз" + w2.getFirstName());
            System.out.println(w1 == w2);
        }
    }
}
