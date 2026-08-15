package com.hibernate.onetomany;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class TeamMember {
	
	@Id
	private int id;
	private int count;
	private String t_name;
	@ManyToOne()
	private TeamLead lead;
	
	public TeamLead getLead() {
		return lead;
	}
	public void setLead(TeamLead lead) {
		this.lead = lead;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public String getT_name() {
		return t_name;
	}
	public void setT_name(String t_name) {
		this.t_name = t_name;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "TeamMember [id=" + id + ", count=" + count + ", t_name=" + t_name +  "]";
	}
	
	
}
