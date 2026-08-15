package com.test.hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name ="person_table")
public class Person {
	
	@Id
	@Column(name = "person_name")
	private String pname;
	@Transient
	private String paddr;
	
	private int page;
	
	public void setPname(String pname) {
		this.pname = pname;
	}
	
	public void setPaddr(String paddr) {
		this.paddr = paddr;
	}
	
	public void setPage(int page) {
		this.page = page;
	}
	
	public String getPname() {
		return this.pname;
	}
	
	public String getPaddr() {
		return this.paddr;
	}
	
	public int getPage() {
		return this.page;
	}
	
	public String toString() {
		return "Person[Name = "+this.pname+ " Address= "+this.paddr+" Age= "+this.page+"]";
	}
}
