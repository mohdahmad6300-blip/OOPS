package com.Class;

public class Constructor 
{
	String name;
	int age;
	
	//No Argument Constructor
	public Constructor()
	{
		name = "Ahmad";
		age  = 21;
		System.out.println("Value Assigned Through Constructor..");
	}
	
	public void display()
	{
		System.out.println("Name : "+name);
		System.out.println("Age  : "+age);
	}

}
