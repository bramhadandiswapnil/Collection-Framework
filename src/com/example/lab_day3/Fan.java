/*Write a Program on OOPs to define Fan class properties and behaviour.
properties :

name : String
coil : String
wings : int
behaviour:
switchOn() : public void
switchOff() : public void*/
package com.example.lab_day3;

public class Fan {
    String name;
    String coil;
    int wings;
    
    public void switchOn(String name, String coil,int wings){
    	System.out.print("My fan is of "+name+" company,");
    	System.out.println(" is of "+coil+" coil ");
    	System.out.println("and it has "+wings+" wings.");
    }
    public void switchoff() {
    	System.out.println("The fan is currently off.");
    }
}
