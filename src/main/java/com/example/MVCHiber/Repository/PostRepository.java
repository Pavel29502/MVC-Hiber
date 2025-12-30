package com.example.MVCHiber.Repository;

import com.example.MVCHiber.Hibernate.HibernateUtil;
import com.example.MVCHiber.model.Post;
import org.hibernate.Session;

import java.util.List;

public class PostRepository {

    public void save(Post post) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            session.persist(post);
            session.getTransaction();
        } finally {
            session.close();
        }
    }

    public Post findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Post.class, id);
        } finally {
            session.close();
        }
    }

    public List<Post> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("FROM Post", Post.class).list();
        } finally {
            session.close();
        }
    }

    public void update(Post post) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        try {
            session.beginTransaction();
            session.merge(post);
            session.getTransaction().commit();
        } finally {
            session.close();
        }
    }

    public void delete(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Post post = session.get(Post.class, id);
            if (post != null) {
                session.remove(post);
            }
            session.getTransaction().commit();
        } finally {
            session.close();
        }
    }
}
