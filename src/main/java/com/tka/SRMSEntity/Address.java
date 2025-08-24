package com.tka.SRMSEntity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;



@Entity
@Table(name = "address", schema ="advjava202dbdemo1")
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // automatic database autoincrement
	private int A_id;

	private String city;
	private String email;
	//bidirectionalmapping
	@OneToOne(mappedBy = "address")
	//private Student student;

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	//public Student getStudent() {
	//	return student;
	//}

	//public void setStudent(Student student) {
		//this.student = student;
	//}

	public Address() {
		super();
	}
//	public Address(int a_id, String city, String email) {
//		super();
//		A_id = a_id;
//		this.city = city;
//		this.email = email;
//	}

	public Address(String city, String email) {
		super();
		this.city = city;
		this.email = email;
	}

	public int getA_id() {
		return A_id;
	}

	public void setA_id(int a_id) {
		A_id = a_id;
	}

	public String getcity() {
		return city;
	}

	public void setcity(String city) {
		this.city = city;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Address [A_id=" + A_id + ", city=" + city + ", email=" + email + "]";
	}

}
/*
 * package com.tka.SRMSentity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "address", schema = "advjava202dbdemo1")
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int A_id;
	private String city;
	private String email;
	
//	Bidirectional Mapping
//	@OneToOne(mappedBy = "Address.A_id")
//    private Student student;

	

	public Address() {
		super();
	}
//	public Address(int a_id, String city, String email) {
//		super();
//		A_id = a_id;
//		this.city = city;
//		this.email = email;
//	}

	public Address(String city, String email) {
		super();
		this.city = city;
		this.email = email;
	}

	public int getA_id() {
		return A_id;
	}

	public void setA_id(int a_id) {
		A_id = a_id;
	}

	public String getcity() {
		return city;
	}

	public void setcity(String city) {
		this.city = city;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
//	public Student getStudent() {
//		return student;
//	}
//
//	public void setStudent(Student student) {
//		this.student = student;
//	}

	@Override
	public String toString() {
		return "Address [city=" + city + ", email=" + email + "]";
	}

}

 */


