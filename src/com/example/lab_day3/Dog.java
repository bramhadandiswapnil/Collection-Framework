/*Program 01
----------
Write a Program on OOPs to define Dog class properties and behaviour.
properties :
name : String
height : double
age : int
behaviour:
getDogInformation() : public void
bark() : public void*/
package com.example.lab_day3;

public class Dog {
      public String name;
      public double height;
      public int age;
      
      public void getDogInformation(){
    	  System.out.println("Dog name is: "+name);
    	  System.out.println("Dog height is: "+height);
    	  System.out.println("Dog age is: "+height);  
      }
      
      public void bark() {
    	  System.out.println(name+" is Woof Woof!!");
      }
}
