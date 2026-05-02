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
        Project p = new Project(
                "AI Project",
                "Machine Learning based system",
                new Date(),
                "Active"
        );

        session.save(p);
        session.getTransaction().commit();

        System.out.println("Record Inserted with ID: " + p.getId());

        
        session.beginTransaction();

        Project proj = session.get(Project.class, p.getId());

        if (proj != null)
        {
            System.out.println("\nProject Details:");
            System.out.println("ID: " + proj.getId());
            System.out.println("Name: " + proj.getName());
            System.out.println("Description: " + proj.getDescription());
            System.out.println("Date: " + proj.getDate());
            System.out.println("Status: " + proj.getStatus());
        }
        else
        {
            System.out.println("Project Not Found");
        }

        session.getTransaction().commit();

        // Close
        session.close();
        sf.close();
    }
}