package com.tka.SRMSController;

import java.util.List;

import com.tka.SRMSEntity.Student;
import com.tka.SRMSservice.StudentService;

public class StudentController {
	StudentService service=null;

	public List<Student> getAllStudent() {
		System.out.println(" in student controller");
		// TODO Auto-generated method stub
		service= new StudentService();
		List<Student > allstudent=service.getAllStudent();
		return allstudent;
	}
	public void InsertStudent() {
		service = new StudentService();
		service.InsertStudent();
		
	}

}
/*
package com.tka.SRMScontroller;

import java.util.List;

import com.tka.SRMSentity.Student;
import com.tka.SRMSservice.StudentService;

public class StudentController {
	
	StudentService service = null;

	public List<Student> getAllStudent() {
		System.out.println("In Student controller");
		
		service = new StudentService();
		List<Student> allstudent = service.getAllStudent();
		return allstudent;
	}

	public void InsertStudent() {
		service = new StudentService();
		service.InsertStudent();
		
	}
	

}*/


