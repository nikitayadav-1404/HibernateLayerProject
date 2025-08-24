package com.tka.SRMSClient;

import java.util.List;

import com.tka.SRMSController.StudentController;
import com.tka.SRMSEntity.Student;

public class StudentClient {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        StudentController Controller = new StudentController(); 
      List<Student> studentdb = Controller.getAllStudent();
      System.out.println(studentdb);
      Controller.InsertStudent();
      //List<Student>  studenorderstdb  =  Controller.getAllOrders(rollno);
	//List<Student>  studenorderstdb1  =  Controller.getAllStudents(city);
	}

}
/*package com.tka.SRMSclient;

import java.util.List;

import com.tka.SRMScontroller.StudentController;
import com.tka.SRMSentity.Student;

public class StudentClient {

	public static void main(String[] args) {
		
		StudentController controller = new StudentController();
		
//		List<Student>  studentdb  =  controller.getAllStudent();
//		System.out.println(studentdb);
		
		//  controller.InsertStudent();
		
//		List<StudentOrders>  studenorderstdb  =  controller.getAllOrders(roll);
//		List<Student>  studenorderstdb  =  controller.getAllStudents(city);

	}

}*/
