package com.Class;

public class Employee 
{
	int id;
	String name;
	float salary;
	
    public Employee()
    {
    	System.out.println("Default Constructor Called..\nPlease Give Arguments to call Parameterized Constructor.");
    }
	public Employee(int id, String name, float salary)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public void getDetails()
	{
		System.out.println("ID     : "+this.id);
		System.out.println("Name   : "+this.name);
		System.out.println("Salary : "+this.salary);
	}
}
