package com.tka.SRMSDao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tka.SRMSEntity.Address;
import com.tka.SRMSEntity.Student;
import com.tka.SRMSEntity.StudentOrder;


public class StudentDao {

	public List<Student> getAllStudent() {
		System.out.println(" in student dao");
		// TODO Auto-generated method stub
		Configuration cfg=new Configuration();//object creation of configuration
		System.out.println(1);
		cfg.configure("hibernate.cfg.xml");//give the file
		System.out.println(2);
		cfg.addAnnotatedClass(Student.class);// error cannot finf annoted class if we not give
		// entity classname.class
		cfg.addAnnotatedClass(Address.class);
		cfg.addAnnotatedClass(StudentOrder.class);
		System.out.println(3);
		SessionFactory factory=cfg.buildSessionFactory();//create buildSessionFactory
		System.out.println(4);
		Session Session = factory.openSession();//alt+shift+l and open session through factory
		System.out.println(5);
		@SuppressWarnings("deprecation")
		Criteria cri=Session.createCriteria(Student.class);
		//List 
		List<Student> studentlist = cri.list();
		return studentlist;
	}
	public void InsertStudent() {
		// TODO Auto-generated method stub
		System.out.println("In Student DAO");

		Configuration cfg = new Configuration();
		System.out.println(1);
		cfg.configure("hibernate.cfg.xml");
		System.out.println(2);
		cfg.addAnnotatedClass(Student.class);
		cfg.addAnnotatedClass(Address.class);
		cfg.addAnnotatedClass(StudentOrder.class);
		System.out.println(3);

		SessionFactory factory = cfg.buildSessionFactory();
		System.out.println(4);

		Session session = factory.openSession();
		System.out.println(5);
		
		Transaction beginTransaction = session.beginTransaction();
		
		Student s1 = new Student("tanu",81);
		//Address ad = new Address("Pune","jay@gmail.com");
	//	s1.setAdd(ad);
		
	  // Address ad1=new Address("pune","tanu@gmail.com");
	  // s1.setAdd(ad1);
		
			
		StudentOrder so1 = new StudentOrder("dosa",50);
		StudentOrder so2 = new StudentOrder("pixxa",200);
		
		so1.setStudent(s1);
		so2.setStudent(s1);
	
		
		List<StudentOrder> sol = new ArrayList<StudentOrder>();
		sol.add(so1);
		sol.add(so2);
		//s1.setStudOrder(sol);
		s1.setStudOrder(sol);
		
		session.save(s1);
		beginTransaction.commit();
		session.close();
	}
	//public void InsertStudent1() {
		// TODO Auto-generated method stubs
		
	//}

}
/*
package com.tka.SRMSdao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tka.SRMSentity.Address;
import com.tka.SRMSentity.Student;
import com.tka.SRMSentity.StudentOrder;

public class StudentDao {

	public List<Student> getAllStudent() {
		System.out.println("In Student DAO");

		Configuration cfg = new Configuration();
		System.out.println(1);
		cfg.configure("hibernate.cfg.xml");
		System.out.println(2);
		cfg.addAnnotatedClass(Student.class);
		cfg.addAnnotatedClass(Address.class);
		cfg.addAnnotatedClass(StudentOrder.class);
		System.out.println(3);

		SessionFactory factory = cfg.buildSessionFactory();
		System.out.println(4);

		Session session = factory.openSession();
		System.out.println(5);
		Criteria cri = session.createCriteria(Student.class);
		List<Student> stduentslist = cri.list();

		return stduentslist;
	}

	public void InsertStudent() {
		// TODO Auto-generated method stub
		System.out.println("In Student DAO");

		Configuration cfg = new Configuration();
		System.out.println(1);
		cfg.configure("hibernate.cfg.xml");
		System.out.println(2);
		cfg.addAnnotatedClass(Student.class);
		cfg.addAnnotatedClass(Address.class);
		cfg.addAnnotatedClass(StudentOrder.class);
		System.out.println(3);

		SessionFactory factory = cfg.buildSessionFactory();
		System.out.println(4);

		Session session = factory.openSession();
		System.out.println(5);
		
		Transaction beginTransaction = session.beginTransaction();
		
		Student s1 = new Student("Jay",88);
		
		Address ad = new Address("Pune","jay@gmail.com");
		s1.setAdd(ad);
		
		StudentOrder so1 = new StudentOrder("Poha",25);
		StudentOrder so2 = new StudentOrder("idali",50);
		
		so1.setS1(s1);
		so2.setS1(s1);
		
		List<StudentOrder> sol = new ArrayList<StudentOrder>();
		sol.add(so1);
		sol.add(so2);
		s1.setStu_order(sol);
		
		session.save(s1);
		beginTransaction.commit();
		session.close();
	}

}*/


