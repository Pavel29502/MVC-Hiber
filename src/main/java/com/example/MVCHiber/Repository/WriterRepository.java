package com.example.MVCHiber.Repository;

import com.example.MVCHiber.Hibernate.HibernateUtil;
import com.example.MVCHiber.model.Writer;
import org.hibernate.Session;

import java.util.List;

public class WriterRepository {

    public void save(Writer writer) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            session.persist(writer);
            session.getTransaction().commit();
        } finally {
            session.close();
        }
    }

    public Writer findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Writer.class, id);
        } finally {
            session.close();
        }
    }

    public List<Writer> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("FROM Writer", Writer.class).list();
        } finally {
            session.close();
        }
    }

    public void update(Writer writer) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            session.merge(writer);
            session.getTransaction().commit();
        } finally {
            session.close();
        }
    }

    public void delete(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Writer writer = session.get(Writer.class, id);
            if (writer != null) {
                session.remove(writer);
            }
            session.getTransaction().commit();
        } finally {
            session.close();
        }

    }
}
