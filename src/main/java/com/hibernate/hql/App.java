package com.hibernate.hql;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.service.ServiceRegistry;

import java.util.List;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App {

	public static void main(String[] args) {
		
		Configuration config = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Employee.class);
		
		ServiceRegistry registry= new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
		
		SessionFactory sf = config.buildSessionFactory(registry);
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		
		Employee emp1 = new Employee();
		Employee emp2 = new Employee();
		Employee emp3 = new Employee();
		
		emp1.setEmpId(101);
		emp1.setEmpName("Nikita");
		emp1.setDept("IT");
		
		emp2.setEmpId(102);
		emp2.setEmpName("Dipika");
		emp2.setDept("Electrical");
		
		emp3.setEmpId(103);
		emp3.setEmpName("Sarth");
		emp3.setDept("E & TC");
		
		session.persist(emp1);
		session.persist(emp2);
		session.persist(emp3);
		
		
//		Query<Employee> query = session.createQuery("from Employee");
//		
//		List<Employee> e1 = query.getResultList();
//		for(Employee e:e1) {
//			System.out.println(e);
//		}
		
//		Query<Employee> query = session.createQuery("from Employee where id= :id");
//		
//		query.setParameter("id",101);
//		
//		System.out.println(query.getSingleResult());
		
		Query<?> query = session.createQuery("update Employee set empName = :empName where id= :id");
		query.setParameter("empName", "ABC");
		query.setParameter("id", 101);
		
		int count = query.executeUpdate();
		System.out.println(count+"no. of records updated");
		tx.commit();

	}

}
