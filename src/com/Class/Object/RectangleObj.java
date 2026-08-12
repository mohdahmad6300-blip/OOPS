package com.Class.Object;
import com.Class.Rectangle;
import java.util.Scanner;
public class RectangleObj 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Length of Rectangle : ");
		int l = sc.nextInt();
		System.out.print("Enter Breadth of Rectangle : ");
		int b = sc.nextInt();
		
		Rectangle r = new Rectangle(l,b);
		
		 
		int area = r.area();
        System.out.println("Area : "+area);
        int para = r.parameter();
        System.out.println("Parameter : "+para);
        sc.close();
	}

}
