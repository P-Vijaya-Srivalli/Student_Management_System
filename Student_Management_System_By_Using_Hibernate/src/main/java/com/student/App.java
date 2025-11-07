package com.student;

import com.student.service.StudentService;

public class App 
{
    public static void main( String[] args )
    {
       StudentService studentService=new StudentService();
       
       //insert details
       studentService.studentRegistration();
       
       //based on primary key
       studentService.selectStudentDetailsByUsingId();
       studentService.updateStudentStreamByUsingId();
       studentService.deleteStudentDetailsByUsingId();
       
       //based on other keys other than primary key
       studentService.updateStudentMobileNumberByUsingEmailId();
       studentService.deleteStudentDetailsByUsingStream();
       studentService.selectStudentDetailsByUsingEmailId();
       studentService.selectStudentDetailsByUsingGender();
       studentService.selectStudentDetailsByUsingEmailIdAndMobileNumber();
      
    }
}
