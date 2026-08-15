package com.hibernate.manytomany;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App {

	public static void main(String[] args) {
		
		Configuration config = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Teacher.class).addAnnotatedClass(Student.class);
		
		ServiceRegistry registry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
		
		SessionFactory sf = config.buildSessionFactory(registry);
		Session session = sf.openSession();
	
		Student s1 = new Student();
		s1.setRoll_no(1);
		s1.setS_name("Niki");
		
		Teacher t1 = new Teacher();
		t1.setT_id(101);
		t1.setTeach_name("Dumbre S.G");
		t1.setSub_name("English");
		t1.getStud().add(s1);
		
		Transaction tx = session.beginTransaction();
		
		session.persist(s1);
		session.persist(t1);
		tx.commit();
		session.close();
		sf.close();
		
		
	}

}
