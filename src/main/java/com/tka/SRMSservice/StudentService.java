package com.tka.SRMSservice;

import java.util.List;

import com.tka.SRMSDao.StudentDao;
import com.tka.SRMSEntity.Student;

public class StudentService {
	StudentDao dao=null;

	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		System.out.println(" in student service");
		dao=new StudentDao();
		List<Student> allstudent =dao.getAllStudent();
		return allstudent;
	}
	public void InsertStudent() {
		// TODO Auto-generated method stub
		dao = new StudentDao();
		dao.InsertStudent();
	}

}
/*
 package com.tka.SRMSservice;

import java.util.List;

import com.tka.SRMSdao.StudentDao;
import com.tka.SRMSentity.Student;

public class StudentService {

	StudentDao dao = null;
	
	public List<Student> getAllStudent() {
		System.out.println("In Student Service");
		dao = new StudentDao();
		List<Student> allstudent = dao.getAllStudent();
		return allstudent;
	}

	public void InsertStudent() {
		// TODO Auto-generated method stub
		dao = new StudentDao();
		dao.InsertStudent();
		
	}

}

 */
