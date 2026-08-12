package com.Class;

public class Rectangle 
{
	int l,w;
   public Rectangle()
   {
	   System.out.println("Default Constructor Called..\nGive Argumemnts to call Parameterized Constructor");
   }
   
  public Rectangle(int l,int w)
   {
	  this.l = l;
	  this.w = w;
	  System.out.println("Rectangle :");
	  System.out.println("Length  = "+this.l);
	  System.out.println("Breadth = "+this.w+"\n");
   }
   
   public int area()
   {
	   return l*w;
	   
   }
   
   public int parameter()
   {
	   return 2*(l+w);
   }
}
