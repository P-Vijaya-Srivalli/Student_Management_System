package com.student.service;

import java.util.Scanner;

import com.student.DAO.StudentDAO;
import com.student.entity.StudentDetails;

public class StudentService
{
	StudentDAO studentDAO=new StudentDAO();
	
	Scanner scanner=new Scanner(System.in);
	
	public void studentRegistration()
	{
		System.out.println("Enter Student name");
		String name = scanner.next();

		System.out.println("Enter Student stream");
		String stream = scanner.next();

		System.out.println("Enter Student emailid");
		String emailid = scanner.next();
		
		System.out.println("Enter Student mobile number");
		long mobilenumber = scanner.nextLong();

		System.out.println("Enter Student gender");
		String gender = scanner.next();
		
		System.out.println("Enter Student address");
		String address = scanner.next();
		
		StudentDetails studentDetails=new StudentDetails();
		
		studentDetails.setName(name);
		studentDetails.setEmailid(emailid);
		studentDetails.setAddress(address);
		studentDetails.setGender(gender);
		studentDetails.setMobilenumber(mobilenumber);
		studentDetails.setStream(stream);
		
		studentDAO.insertStudentDetails(studentDetails);
		
		
	}

	public void selectStudentDetailsByUsingId()
	{
		
		System.out.println("Enter Student id");
		int id = scanner.nextInt();

		studentDAO.getStudentDetailsByUsingId(id);
	}

	public void updateStudentStreamByUsingId()
	{
		
		System.out.println("Enter Student id");
		int id = scanner.nextInt();
		
		System.out.println("Enter Student Stream");
		String stream = scanner.next();
		
		studentDAO.updateStudentStreamByUsingId(id, stream);
	}
	
	public void deleteStudentDetailsByUsingId()
	{
		
		System.out.println("Enter Student id");
		int id = scanner.nextInt();

		studentDAO.deleteStudentStreamByUsingId(id);
	}
	
	
	public void updateStudentMobileNumberByUsingEmailId() 
	{
		
		System.out.println("Enter Student New MobileNumber");
		long mobile = scanner.nextLong();
		
		System.out.println("Enter Student Email id");
		String emailid = scanner.next();
		
		studentDAO.updateStudentMobileNumberByUsingEmailid(mobile,emailid);
		
	}
	
	public void deleteStudentDetailsByUsingStream()
	{
		System.out.println("Enter Student Stream");
		String stream = scanner.next();
		
		studentDAO.deleteStudentDetailsByUsingStream(stream);
		
	}
	
	public void selectStudentDetailsByUsingEmailId() 
	{
		System.out.println("Enter Student Email id");
		String emailid = scanner.next();

		studentDAO.getStudentDetailsByUsingEmailId(emailid);
	}
	
	public void selectStudentDetailsByUsingGender() 
	{
		System.out.println("Enter Student Gender");
		String gender = scanner.next();

		studentDAO.findStudentDetailsByUsingGender(gender);
	}

	public void selectStudentDetailsByUsingEmailIdAndMobileNumber()
	{
		System.out.println("Enter Student Email id");
		String emailid = scanner.next();

		System.out.println("Enter Student MobileNumber");
		long mobilenumber = scanner.nextLong();
		
		studentDAO.selectStudentDetailsByUsingEmailIdAndMobileNumber(emailid, mobilenumber);
	}
	
}
