package com.klef.fsad.exam;

import java.util.List;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        try {
            // I. INSERT RECORD (Persistent Object)
            Transaction t1 = session.beginTransaction();
            Movie movie = new Movie();
            movie.setName("Inception");
            movie.setDate("2010-07-16");
            movie.setStatus("Released");

            session.save(movie); 
            t1.commit();
            System.out.println(">>> Record Inserted Successfully!");

            // II. HQL OPERATION 1: Select All
            System.out.println("\n--- HQL: Fetching All Movies ---");
            Query<Movie> query1 = session.createQuery("from Movie", Movie.class);
            List<Movie> movieList = query1.getResultList();
            movieList.forEach(System.out::println);

            // III. HQL OPERATION 2: Update Status by Name
            System.out.println("\n--- HQL: Updating Movie Status ---");
            Transaction t2 = session.beginTransaction();
            String hqlUpdate = "update Movie set status = :newStatus where name = :mName";
            Query query2 = session.createQuery(hqlUpdate);
            query2.setParameter("newStatus", "Classic");
            query2.setParameter("mName", "Inception");
            
            int rowsAffected = query2.executeUpdate();
            t2.commit();
            System.out.println(">>> Rows Updated: " + rowsAffected);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            sf.close();
        }
    }
}