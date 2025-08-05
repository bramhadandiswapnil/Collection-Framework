/*Assignment 02
--------------
Create an Employee class (BLC Class)

Properties/Attributes [private for all fields]

names		 Type
--------	---------------		
 firstName   	:String   
 lastName      	:String  
 employeeId 	:int  
 salary  	:double  
 NoOfProject 	:int 

Implement parameterized constructors to initialize these properties.

Generate toString() method to print Object Properties.

implement calculateSalary() method that will add extra ammount in salary based on NoOfProject.

Return Type     : void
Access modifier :public

NoOfProject is more than 5 and less than 10 then add 5000
NoOfProject is more than 10 and less that 20 then add 10000
NoOfProject is more than 20 then add 15000

Take another class Tester (ELC Class) which is having main method and instantiate the Employee object and execute the methods.


Test Case 1: 
----------------
Valid Input with Projects Between 6 and 10
Input:

firstName: John
lastName: Doe
employeeId: 101
salary: 50000.00
NoOfProject: 7

Expected Output:

After executing calculateSalary(), the salary should be updated to 55000.00.
Print output showing the updated salary: 55000.00.

Test Case 2:
---------------
 Invalid Number of Projects (Negative Value)
Sample Input:

firstName: Michael
lastName: Johnson
employeeId: 105
salary: 45000.00
NoOfProject: -5

Expected Output:

Print an error message indicating invalid number of projects (e.g., "Number of projects cannot be negative").
Salary remains 45000.00.
*/
package com.example.lab_day6;

public class EmployeeDetails {

	String firstName;
	String lastName;
	int employeeId;
	int NoOfProject;
	double salary;
	
	public EmployeeDetails(String fn,String ln,int id,int noOfp,double sal) {
		firstName = fn;
		lastName = ln;
		employeeId = id;
		NoOfProject = noOfp;
		salary = sal;
		
		calculateSalary();
	}
	
	public void calculateSalary() {
		if(NoOfProject < 0) {
			System.err.println("Number of projects cannot be negative");
		}
		else if(NoOfProject >= 5 && NoOfProject <= 10) {
			salary += 5000;
		}
		else if(NoOfProject >= 10 && NoOfProject <= 20) {
			salary += 10000;
		}
		else {
			salary += 15000;
		}
		if(NoOfProject > 0) {
			System.out.println(toString());
		}
	}

	@Override
	public String toString() {
		return "EmployeeDetails [firstName=" + firstName + ", lastName=" + lastName + ", employeeId=" + employeeId
				+ ", NoOfProject=" + NoOfProject + ", salary=" + salary + "]";
	}
	
	
	
}
