package com.example.MVCHiber.Repository;

import com.example.MVCHiber.Hibernate.HibernateUtil;
import com.example.MVCHiber.model.Label;
import org.hibernate.Session;

import java.util.List;

public class LabelRepository {

    public void save(Label label) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            session.persist(label);
            session.getTransaction().commit();
        } finally {
            session.close();
        }
    }

    public Label findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Label.class, id);
        } finally {
            session.close();
        }
    }

    public List<Label> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("FROM Label", Label.class).list();
        } finally {
            session.close();
        }
    }

    public void update(Label label) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            session.merge(label);
            session.getTransaction().commit();
        } finally {
            session.close();
        }
    }

    public void delete(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Label label = session.get(Label.class, id);
            if(label != null) {
                session.remove(label);
            }
            session.getTransaction().commit();
        } finally {
            session.close();
        }
    }
}
