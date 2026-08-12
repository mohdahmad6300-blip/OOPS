package com.Class.Object;
import com.Class.Calculator;
import java.util.Scanner;
public class CalculatorObj 
{

	public static void main(String[] args) 
	{
	Scanner sc = new Scanner(System.in);
	Calculator c = new Calculator();
	
	System.out.print("Enter Two Numbers : ");
	int a = sc.nextInt();
	int b = sc.nextInt();
	
	int add = c.add(a, b);
	int sub = c.sub(a, b);
	float mul = c.mul(a, b);
	float div = c.div(a, b);
	
	System.out.println("Addition       : "+add);
	System.out.println("Subtraction    : "+sub);
	System.out.println("Multiplication : "+mul);
	System.out.println("Division       : "+div);
	
	sc.close();
	}
	

}
