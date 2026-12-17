package com.aryan.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.aryan.hibernate.Entity.StudentCourse;

public class Demo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();

        
        try (Session session = factory.openSession()) {

            Transaction tx = session.beginTransaction();

            StudentCourse sc1 = new StudentCourse(
                    new StudentCourseId(101, 501),
                    "Aryan",
                    "Java"
            );

            StudentCourse sc2 = new StudentCourse(
                    new StudentCourseId(101, 502),
                    "Aryan",
                    "Hibernate"
            );

            StudentCourse sc3 = new StudentCourse(
                    new StudentCourseId(102, 501),
                    "Rahul",
                    "Java"
            );

            session.persist(sc1);
            session.persist(sc2);
            session.persist(sc3);

            tx.commit();

            System.out.println("Records inserted successfully!");
        }

        try (Session session = factory.openSession()) {

            StudentCourseId id = new StudentCourseId(101, 501);

            StudentCourse sc = session.find(StudentCourse.class, id);

            System.out.println("READ:");
            System.out.println(sc);
        }

        
        factory.close();
    }
}