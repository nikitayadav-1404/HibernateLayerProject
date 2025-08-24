package com.tka.SRMSEntity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;


@Entity
@Table(name = "student")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int rollno;
	private String name;
	private int marks;
	//unidirectional mapping
	//@OneToOne(cascade = CascadeType.ALL)// if student address is delete,update,insert  cascade delete data from student
	//@JoinColumn(name="address_id",referencedColumnName = " A_id")
//	@OneToMany(cascade = CascadeType.ALL)// if student address is delete,update,insert  cascade delete data from student
	//@JoinColumn(name="address_id",referencedColumnName = " A_id")
	// private List<Address>add;
	//private Address add;
	// @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
	@OneToMany(mappedBy = "student",cascade = CascadeType.ALL,orphanRemoval = true)
	//@OneToOne(cascade = CascadeType.ALL)  // Assuming each student has one address
   // @JoinColumn(name = "address_id")// Column name in `student` table
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="address_id", referencedColumnName = "A_id")
	private Address add;
	
	 @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
	    private List<StudentOrder> studOrder;

	//private List<StudentOrder> stud_order;
     public Student() {
		super();
	}
//	private Address add;
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	
	//public Address getAdd() {
	//	return add;
	//}


	//public void setAdd1(Address add) {
	//	this.add = add;
	//}

	public Student(String name, int marks) {
		super();
		this.name = name;
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + "]";
	}
	//public void setAdd(Address ad) {
		// TODO Auto-generated method stub
	
	public void setAdd(Address ad) {
		// TODO Auto-generated method stub
		
	}
	public void setStud_order(List<StudentOrder> sol) {
		// TODO Auto-generated method stub
		
	}
	public List<StudentOrder> getStudOrder() {
		return studOrder;
	}
	public void setStudOrder(List<StudentOrder> studOrder) {
		this.studOrder = studOrder;
	}
	public Address getAdd() {
		return add;
	}
	
	
	//}


}
/*
 * package com.tka.SRMSentity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;


@Entity
@Table(name = "student", schema = "advjava202dbdemo1")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int roll;
	private String name;
	private int marks;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="address_id", referencedColumnName = "A_id")
	private Address add;
	
	
	@OneToMany(mappedBy = "student",cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<StudentOrder> stu_order;


	public Student() {
		super();
	}


	public Student(String name, int marks) {
		super();
		this.name = name;
		this.marks = marks;
	}
	
	


	public int getRoll() {
		return roll;
	}


	public void setRoll(int roll) {
		this.roll = roll;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}


	public Address getAdd() {
		return add;
	}


	public void setAdd(Address add) {
		this.add = add;
	}


	public List<StudentOrder> getStu_order() {
		return stu_order;
	}


	public void setStu_order(List<StudentOrder> stu_order) {
		this.stu_order = stu_order;
	}


	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + "]";
	}
	
	
	
	

}*/

