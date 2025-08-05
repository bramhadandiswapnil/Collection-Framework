/*Program 02:
-----------
Write a Program on OOPs to define Employee class properties and behaviour.

properties :
employeeId : int
employeeName : String
employeeSalary : double

Initialize these properties with the help of Methods using Scanner class not by using Object reference.

behavior:
setEmployeeData() : public void
getEmployeeData() : public void*/
package com.example.lab_day4;

public class Employee {
    int employeeId;
    String employeeName;
    double employeeSalary;
    
    public void setEmployeeData(int id,String n,double s){
    	employeeId = id;
    	employeeName = n;
    	employeeSalary = s;
    }
    public void getEmployeeData(){
    	System.out.println("The employee id is: "+employeeId);
    	System.out.println("The employee name is: "+employeeName);
    	System.out.println("The employee salary is: "+employeeSalary);
    }
}
