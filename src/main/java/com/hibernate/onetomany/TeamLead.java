package com.hibernate.onetomany;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class TeamLead {
	@Id
	private int emp_id;
	private String lead_name;
	private String dept;
//	,fetch=FetchType.EAGER
	@OneToMany(mappedBy="lead",fetch=FetchType.LAZY)
	private List<TeamMember> members = new ArrayList<>();

	public int getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}

	public String getLead_name() {
		return lead_name;
	}

	public void setLead_name(String lead_name) {
		this.lead_name = lead_name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public List<TeamMember> getMembers() {
		System.out.println("in get members"+members);
		return members;
	}

	public void setMembers(List<TeamMember> members) {
		this.members = members;
	}

	@Override
	public String toString() {
		return "TeamLead [emp_id=" + emp_id + ", lead_name=" + lead_name + ", dept=" + dept +
				 "]";
	}
	
	
}
