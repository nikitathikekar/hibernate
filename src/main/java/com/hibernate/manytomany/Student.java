package com.hibernate.manytomany;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Transient;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Student {
	
	@Id
	private int roll_no;
	private String s_name;
	
	@ManyToMany(mappedBy="stud")
	private List<Teacher> teacher= new ArrayList<>();

	public int getRoll_no() {
		return roll_no;
	}

	public void setRoll_no(int roll_no) {
		this.roll_no = roll_no;
	}

	public String getS_name() {
		return s_name;
	}

	public void setS_name(String s_name) {
		this.s_name = s_name;
	}

	public List<Teacher> getTeacher() {
		return teacher;
	}

	public void setTeacher(List<Teacher> teacher) {
		this.teacher = teacher;
	}

	@Override
	public String toString() {
		return "Student [roll_no=" + roll_no + ", s_name=" + s_name + ", teacher=" + teacher + "]";
	}

}
