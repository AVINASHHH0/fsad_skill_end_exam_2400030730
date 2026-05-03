package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        // 1. INSERT
        Vehicle v = new Vehicle("Car", "Luxury Vehicle", new Date(), "Available");
        session.save(v);
        System.out.println("Inserted Successfully!");

        // 2. UPDATE
        int vid = v.getId(); // use inserted id

        Vehicle v2 = session.get(Vehicle.class, vid);
        if(v2 != null) {
            v2.setName("Updated Car");
            v2.setStatus("Sold");
            session.update(v2);
            System.out.println("Updated Successfully!");
        }

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}