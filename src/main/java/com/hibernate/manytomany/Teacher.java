package com.hibernate.manytomany;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Teacher {
	
	@Id
	private int t_id;
	private String teach_name;
	private String sub_name;
	
	@ManyToMany
	private List<Student> stud = new ArrayList<>();

	public int getT_id() {
		return t_id;
	}

	public void setT_id(int t_id) {
		this.t_id = t_id;
	}

	public String getTeach_name() {
		return teach_name;
	}

	public void setTeach_name(String teach_name) {
		this.teach_name = teach_name;
	}

	public String getSub_name() {
		return sub_name;
	}

	public void setSub_name(String sub_name) {
		this.sub_name = sub_name;
	}

	public List<Student> getStud() {
		return stud;
	}

	public void setStud(List<Student> stud) {
		this.stud = stud;
	}

	@Override
	public String toString() {
		return "Teacher [t_id=" + t_id + ", teach_name=" + teach_name + ", sub_name=" + sub_name + ", stud=" + stud
				+ "]";
	}
	
	
}
