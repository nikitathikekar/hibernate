package com.hibernate.embeddable.test;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Id;
// If we use @Embeddable annotation it is not creating new  table instead it is adding that fields to
//other table in which we have use object/reference of this class
@Embeddable
public class Department {

	private String dept_name;
	private int dept_team_mem_count;
	public String getDept_name() {
		return dept_name;
	}
	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}
	public int getDept_team_mem_count() {
		return dept_team_mem_count;
	}
	public void setDept_team_mem_count(int dept_team_mem_count) {
		this.dept_team_mem_count = dept_team_mem_count;
	}

	@Override
	public String toString() {
		return "Department [dept_name=" + dept_name + ", dept_team_mem_count="
				+ dept_team_mem_count + "]";
	}
	
}
