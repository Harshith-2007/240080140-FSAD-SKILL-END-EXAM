package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();

        cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        cfg.setProperty("hibernate.connection.url",
                "jdbc:mysql://localhost:3306/fsadendexam?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
        cfg.setProperty("hibernate.connection.username", "root");
        cfg.setProperty("hibernate.connection.password", "root");

        cfg.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        cfg.setProperty("hibernate.hbm2ddl.auto", "update");
        cfg.setProperty("hibernate.show_sql", "true");
        cfg.setProperty("hibernate.format_sql", "true");

        cfg.addAnnotatedClass(Movie.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Movie m1 = new Movie(101, "Pushpa", LocalDate.of(2021, 12, 17),
                "Released", "Telugu", 8.1);

        Movie m2 = new Movie(102, "Kalki", LocalDate.of(2024, 6, 27),
                "Released", "Telugu", 8.5);

        Movie m3 = new Movie(103, "Salaar", LocalDate.of(2023, 12, 22),
                "Released", "Telugu", 7.8);

        session.persist(m1);
        session.persist(m2);
        session.persist(m3);

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        String hql = "update Movie set name = ?1, status = ?2 where id = ?3";

        Query query = session.createQuery(hql);
        query.setParameter(1, "Pushpa 2");
        query.setParameter(2, "Blockbuster");
        query.setParameter(3, 101);

        int rows = query.executeUpdate();

        tx2.commit();

        System.out.println(rows + " record updated successfully");

        session.close();
        sf.close();
    }
}