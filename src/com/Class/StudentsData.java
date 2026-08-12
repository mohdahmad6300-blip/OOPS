package com.Class;

public class StudentsData 
{
	String name;
	int age;
	long rollNo;
	float marks;
	long id;
	String course;
	
	public void setName(String name)
	{
		this.name = name;
	}
	public void setCourse(String course)
	{
		this.course = course;
	}
	public void setAge(int age)
	{
		this.age = age;
	}
	public void setRoll(long rollNo)
	{
		this.rollNo = rollNo;
	}
	public void setMarks(float marks)
	{
		this.marks = marks;
	}
	public void setId(long id)
	{
		this.id = id;
	}
	public void studentDetails()
	{
		System.out.println("Student Name     : "+this.name);
		System.out.println("Student Age      : "+this.age);
		System.out.println("Student Course   : "+this.course);
		System.out.println("Student Roll no. : "+this.rollNo);
		System.out.println("Student Id       : "+this.id);
		System.out.println("Student Marks    : "+this.marks);
	}

}
