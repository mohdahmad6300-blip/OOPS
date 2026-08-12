package com.Class.Object;
import com.Class.Functions;
import java.util.Scanner;
public class FunctionsObj 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Functions f = new Functions();
		
		System.out.print("Enter Length then Breadth : ");
		float l = sc.nextFloat();
		float b = sc.nextFloat();
		
		float a = f.area(l, b);
		float p = f.parameter(l, b);
		
		System.out.println("Area of Rectangle      : "+a);
		System.out.println("Parameter of Rectangle : "+p);
		
		sc.close();
		

	}

}
