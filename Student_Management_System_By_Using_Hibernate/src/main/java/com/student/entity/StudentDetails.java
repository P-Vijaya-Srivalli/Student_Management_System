package com.student.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Student_Details")
public class StudentDetails
{
	@Id
	@Column(name="Student_Id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Student_Name",nullable = false)
	private String name;
	@Column(name="Student_Emailid",nullable = false,unique = true)
	private String emailid;
	@Column(name="Student_Stream",nullable = false)
	private String stream;
	@Column(name="Student_Mobile_Number",nullable = false)
	private long mobilenumber;
	@Column(name="Student_Gender",nullable = false)
	private String gender;
	@Column(name="Student_Address",nullable = false)
	private String address;
	
	public StudentDetails() {
	}

	public StudentDetails(int id, String name, String emailid, String stream, long mobilenumber, String gender,
			String address) 
	{
		super();
		this.id = id;
		this.name = name;
		this.emailid = emailid;
		this.stream = stream;
		this.mobilenumber = mobilenumber;
		this.gender = gender;
		this.address = address;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public String getStream() {
		return stream;
	}

	public void setStream(String stream) {
		this.stream = stream;
	}

	public long getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() 
	{
		return "StudentDetails [id=" + id + ", name=" + name + ", emailid=" + emailid + ", stream=" + stream
				+ ", mobilenumber=" + mobilenumber + ", gender=" + gender + ", address=" + address + "]";
	}

	
	
}
