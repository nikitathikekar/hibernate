package com.test.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.Service;
import org.hibernate.service.ServiceRegistry;


public class App 
{
    public static void main( String[] args )
    {
        Configuration config = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Person.class);
        
        ServiceRegistry registry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
        
        SessionFactory sf = config.buildSessionFactory(registry);
        
        Session session = sf.openSession();
        
        Transaction tx = session.beginTransaction();
        
        Person per = new Person();
//        per.setPname("Nikita");
//        per.setPaddr("Punee");
//        per.setPage(24);
//        
//        session.persist(per);
        per = session.get(Person.class, "Nikita");
        System.out.println(per);
        
//        session.remove(per);
//        System.out.println(per); 
        
        tx.commit();
        session.close();
        sf.close();
    }
}
