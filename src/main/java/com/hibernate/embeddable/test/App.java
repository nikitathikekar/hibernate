package com.hibernate.embeddable.test;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration; 
import org.hibernate.service.ServiceRegistry;
import org.hibernate.Transaction;

public class App {

	public static void main(String[] args) {
		
		Configuration config = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Employee.class).addAnnotatedClass(Department.class);
		
		ServiceRegistry registry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
		
		SessionFactory sf = config.buildSessionFactory(registry);
		
		Session session = sf.openSession();
		
		Department dept = new Department();
//		dept.setDept_id(1);
		dept.setDept_name("HR");
		dept.setDept_team_mem_count(17);
		
		Employee emp = new Employee();
		emp.setEmp_id(101);
		emp.setE_name("Nikita");
		emp.setE_sal(100000);
		emp.setDept(dept);
		
		Transaction tx = session.beginTransaction();
		session.persist(emp);
//		session.persist(dept);
		tx.commit();
		session.close();
		sf.close();
	}

}
