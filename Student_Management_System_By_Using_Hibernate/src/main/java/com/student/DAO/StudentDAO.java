package com.student.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

import com.student.entity.StudentDetails;

public class StudentDAO 
{
	//Load the persistance.xml file
	
	//As an argument we need to provide the name of persistence unit tag present in the source of persistance.xml file
	EntityManagerFactory  emf=Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
	
	//Establish the Connection and Creation Of Platform
	EntityManager em=emf.createEntityManager();
	
	//To begin the transaction
	EntityTransaction transaction=em.getTransaction();
	//-----------------------------------------------------------------------------------------------
	
	public void insertStudentDetails(StudentDetails studentDetails)
	{
		transaction.begin();
		
		//To perform the operation
		//Insertion
		em.persist(studentDetails);
		System.out.print("Data is inserted into student_details_database");
		
		//To commit the transaction->to store the data permanently
		transaction.commit();
		
		//Close the connection
		emf.close();
	}
	
	//-----------------------------------------------------------------------------------------------
	public void getStudentDetailsByUsingId(int id)
	{
		StudentDetails studentDetails=em.find(StudentDetails.class, id);
		
		if(studentDetails!=null)
		{
			System.out.println("Student Name :"+studentDetails.getName());
			System.out.println("Student Emailid :"+studentDetails.getEmailid());
			System.out.println("Student Mobile Number :"+studentDetails.getMobilenumber());
			System.out.println("Student Stream :"+studentDetails.getStream());
			System.out.println("Student Address :"+studentDetails.getAddress());
			System.out.println("Student Gender :"+studentDetails.getGender());
			
		}
		else
		{
			System.out.println("No Data Found");
		}
	}
	//-----------------------------------------------------------------------------------------------
	public void updateStudentStreamByUsingId(int id,String stream)
	{

		transaction.begin();
		
		StudentDetails studentDetails=em.find(StudentDetails.class, id);
		
		if(studentDetails!=null)
		{
			studentDetails.setStream(stream);//Overriding the previous value
			em.merge(studentDetails);//for update 
			System.out.println("Student stream Updated");
		}
		else
		{
			System.out.println("No Data Found");
		}
		transaction.commit();
		
	}
	//-----------------------------------------------------------------------------------------------------
	public void deleteStudentStreamByUsingId(int id)
	{

		transaction.begin();
		
		StudentDetails studentDetails=em.find(StudentDetails.class, id);
		
		if(studentDetails!=null)
		{
			em.remove(studentDetails);//for delete
			System.out.println("Student data deleted");
		}
		else
		{
			System.out.println("No Data Found");
		}
		transaction.commit();
		emf.close();
	}
	//-----------------------------------------------------------------------------------------------------
	public void updateStudentMobileNumberByUsingEmailid(long mobilenumber,String emailid) 
	{
		//?1-->position placeholder used for dynamic or runtime values
		
		//JPQL query
		String update="update StudentDetails sd set sd.mobilenumber=?1 where sd.emailid=?2";
		
		transaction.begin();
		
		javax.persistence.Query query  = em.createQuery(update);
		
		query.setParameter(1, mobilenumber);
		query.setParameter(2, emailid);
		
		int result=query.executeUpdate();
		
		if(result>0)
		{
			System.out.println("Student Mobile Number Updated");
		}
		else
		{
			System.out.println("No Data Found");
		}
		transaction.commit();
		
		emf.close();
		
	}
	//----------------------------------------------------------------------------------------------------------------
	public void deleteStudentDetailsByUsingStream(String stream)
	{
		String delete=" delete from StudentDetails sd where sd.stream=?1";
		
		transaction.begin();
		
		javax.persistence.Query query  = em.createQuery(delete);
		
		query.setParameter(1, stream);
		
		int result=query.executeUpdate();
		
		if(result>0)
		{
			System.out.println("Student Details Deleted");
		}
		else
		{
			System.out.println("No Data Found");
		}
		transaction.commit();
		
		emf.close();

	}
	//----------------------------------------------------------------------------------------------
	
	public void getStudentDetailsByUsingEmailId(String emailid)
	{
		String select="select sd from StudentDetails sd where sd.emailid=?1 ";
		
		javax.persistence.Query query  = em.createQuery(select);
		
		query.setParameter(1, emailid);
		
		try
		{
		StudentDetails studentDetails=(StudentDetails) query.getSingleResult();
		
		System.out.println(studentDetails);
		}
		catch(NoResultException e)
		{
			System.out.println("No Student details Present");
		}
	}
	
	//-------------------------------------------------------------------------------------------
	
	public void findStudentDetailsByUsingGender(String gender) 
	{
		String select="select student from StudentDetails student where student.gender=?1 ";
		
		javax.persistence.Query query  = em.createQuery(select);
		
		query.setParameter(1, gender);
		
		List<StudentDetails> listOfStudents=query.getResultList();
		
		if (listOfStudents.size()!=0)
		{
			for (StudentDetails studentDetails : listOfStudents) 
			{
				System.out.println("Student Name :"+studentDetails.getName());
				System.out.println("Student Emailid :"+studentDetails.getEmailid());
				System.out.println("Student Mobile Number :"+studentDetails.getMobilenumber());
				System.out.println("Student Stream :"+studentDetails.getStream());
				System.out.println("Student Address :"+studentDetails.getAddress());
				System.out.println("Student Gender :"+studentDetails.getGender());
				System.out.println("------------------------------------------");
			}
		} 
		
		else
		{
			System.out.println("No Student Found");
		}
	}
		//---------------------------------------------------------------------------------------------
	public void selectStudentDetailsByUsingEmailIdAndMobileNumber(String emailid,long mobilenumber)
	{
		String select="select sd from StudentDetails sd where sd.emailid=?1 and sd.mobilenumber=?2 ";
		
		javax.persistence.Query query  = em.createQuery(select);
		
		query.setParameter(1, emailid);
		query.setParameter(2, mobilenumber);
		
		try
		{
		StudentDetails studentDetails=(StudentDetails) query.getSingleResult();
		
		System.out.println("Student Name :"+studentDetails.getName());
		System.out.println("Student Emailid :"+studentDetails.getEmailid());
		System.out.println("Student Mobile Number :"+studentDetails.getMobilenumber());
		System.out.println("Student Stream :"+studentDetails.getStream());
		System.out.println("Student Address :"+studentDetails.getAddress());
		System.out.println("Student Gender :"+studentDetails.getGender());
		System.out.println("------------------------------------------");
		
		}
		
		catch(NoResultException e)
		{
			System.out.println("No Student details Present");
		}
	}

}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


