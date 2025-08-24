package com.tka.SRMSEntity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
@Entity
@Table(name = "studentorder", schema = "advjava202dbdemo1")
public class StudentOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
     private int  o_id;
     private String oname;
     private int oprice;
     private  int rollno;//foregien key
  //  @ManyToOne()
  // @JoinColumn(name="student_id" ,referencedColumnName = "rollno")
     @ManyToOne()
     @JoinColumn(name="student_id")
     private Student student;
	@Override
	public String toString() {
		return "StudentOrder [o_id=" + o_id + ", oname=" + oname + "]";
	}
	public int getO_id() {
		return o_id;
	}
	public void setO_id(int o_id) {
		this.o_id = o_id;
	}
	public String getOname() {
		return oname;
	}
	public void setOname(String oname) {
		this.oname = oname;
	}
	public int getOprice() {
		return oprice;
	}
	public void setOprice(int oprice) {
		this.oprice = oprice;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public Student getStudent() {
	    return student;
	}

	public void setStudent(Student student) {
	    this.student = student;
	}
	
	public StudentOrder(String oname, int oprice) {
		super();
		this.oname = oname;
		this.oprice = oprice;
	}
	public StudentOrder() {
		super();
	}
     
}
/*
  package com.tka.SRMSentity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name = "studentorder", schema = "advjava202dbdemo1")
public class StudentOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int o_id;
	private String oname;
	private int oprice;
	// private int roll;

	@ManyToOne()
	@JoinColumn(name = "student_id", referencedColumnName = "roll")
	private Student student;

	public StudentOrder() {
		super();
	}

	public StudentOrder(String oname, int oprice) {
		super();
		this.oname = oname;
		this.oprice = oprice;
	}

	public int getO_id() {
		return o_id;
	}

	public void setO_id(int o_id) {
		this.o_id = o_id;
	}

	public String getOname() {
		return oname;
	}

	public void setOname(String oname) {
		this.oname = oname;
	}

	public int getOprice() {
		return oprice;
	}

	public void setOprice(int oprice) {
		this.oprice = oprice;
	}

	public Student getS1() {
		return student;
	}

	public void setS1(Student s1) {
		this.student = s1;
	}

	@Override
	public String toString() {
		return "StudentOrder [o_id=" + o_id + ", oname=" + oname + "]";
	}

}*/
