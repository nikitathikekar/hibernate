package com.hibernate.onetomany;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import java.util.Collection;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import java.util.List;
import java.util.ArrayList;
public class App {

	public static void main(String[] args) {
		
		Configuration config = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(TeamLead.class).addAnnotatedClass(TeamMember.class);
		
		ServiceRegistry registry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
		
		SessionFactory sf = config.buildSessionFactory(registry);
		Session session = sf.openSession();
	
		TeamLead tl = new TeamLead();
		tl.setEmp_id(101);
		tl.setLead_name("ABC");
		tl.setDept("Technical");
		

		TeamMember tm = new TeamMember();
		tm.setId(1001);
		tm.setCount(10);
		tm.setT_name("Ticketing Team");
		tm.setLead(tl);
		
		System.out.println(tm+"kjhgfd");
		
		TeamMember tm2 = new TeamMember();
		tm2.setId(1002);
		tm2.setCount(20);
		tm2.setT_name("CR Team");
		tm2.setLead(tl);
			
		List <TeamMember> team_mem = new ArrayList<>();
		team_mem.add(tm);
		team_mem.add(tm2);
		tl.setMembers(team_mem);
		
		System.out.println(tl+"mmmmmmmmmmmmmm");
		
		Transaction tx = session.beginTransaction();
		
		session.persist(tm);
		session.persist(tm2);
		session.persist(tl);
		tx.commit();
		session.clear();
		
		System.out.println("=============before loading");
		TeamLead t3 = session.get(TeamLead.class, 101);
		System.out.println("=============after loading");
		System.out.println(t3);
		System.out.println("=============printing");
		Collection <TeamMember> t4 = t3.getMembers();
		System.out.println("=============acceesing members");
		for (TeamMember tt : t4) {
			System.out.println(tt);
		}
		System.out.println("=============end");
		
	}

}
