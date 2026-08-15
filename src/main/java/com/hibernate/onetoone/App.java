package com.hibernate.onetoone;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

	public static void main(String[] args) {
		
		Configuration config = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class).addAnnotatedClass(Laptop.class);
		
		ServiceRegistry registry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
		
		SessionFactory sf = config.buildSessionFactory(registry);
		
		Session session = sf.openSession();
		
		Transaction tx = session.beginTransaction();
		
		Laptop lap = new Laptop();
		lap.setLid(101);
		lap.setLname("Dell");
		
		Student stud  = new Student();
		stud.setRoll_no(1);
		stud.setStud_name("Niki");
		stud.setMarks(84);
		stud.setLaptop(lap);
		
		session.persist(lap);
		session.persist(stud);
		
		tx.commit();
		session.close();
		sf.close();
		
	}

}
