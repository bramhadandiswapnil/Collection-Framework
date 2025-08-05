package com.example.enum_demo;

public class EmployeeTester {

	public static void main(String[] args) {
		
		Employee e1 = new Manager("Swapnil", 17, 20000, ManagerType.HR);
		Employee e2 = new Clerk("Piyush", 20, 5000, 75, 90);
		
        e1.setSalary(e1.getSalary());
        System.out.println(e1.getSalary());
        
        e2.setSalary(e2.getSalary());
        System.out.println(e2.getSalary());
        
        if(e2 instanceof Clerk clerk) {
        	clerk.setSpeed(90);
        	clerk.setAccuracy(90);
        }
        
        e2.setSalary(5000);
        System.out.println(e2.getSalary());         
  }
}
