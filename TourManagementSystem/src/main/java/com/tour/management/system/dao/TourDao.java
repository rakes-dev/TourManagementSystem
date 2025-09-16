package com.tour.management.system.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
//import org.hibernate.query.Query;
import com.tour.management.system.entity.Tour;
import com.tour.management.system.util.HibernateUtil;

public class TourDao {

    public void saveTour(Tour tour) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(tour); // Use persist for saving new entity
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Tour getTourById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Tour.class, id);
        }
    }

    public List<Tour> getAllTours() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Tour", Tour.class).list();
        }
    }

    public void updateTour(Tour tour) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(tour); // Use merge for updating existing entity
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void deleteTour(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Tour tour = session.get(Tour.class, id);
            if (tour != null) {
                session.remove(tour); // Use remove for deleting entity
                System.out.println("Tour with ID " + id + " has been deleted.");
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}