/*Assignment : 01
---------------
Create a BLC class Student :

Attributes /Object Properties [Access modifier must be private]

name String : The name of the student.
age int : The age of the student.
grade String : The grade of the student.

Take a parameterized constructor to initialize these properties

Generate toString() method to print Object Properties :

In addition to these attributes, implement the following:

Static Method: Create a static factory method called getStudentObject() in the Student class. This method should:

Prompt the user to enter values for name, age, and grade.
Initialize a new Student object with the provided values.
Return the created Student object.

Create an ELC class TestStudent
Main Method: In the main method, write code to:

Ask the user for the number of Student objects they want to create.
Use a loop to call the getStudentObject()() method the specified number of times, 
After creating all Student objects, use a loop to display the details of each student using the toString method.
*/
package com.example.lab_day8;

import java.util.Scanner;

public class Student {

	private String name;
	private int age;
	private String grade;
	static Scanner sc = new Scanner(System.in);

	
	public Student(String name, int age, String grade) {
		this.name = name;
		this.age = age;
		this.grade = grade;
	}
	
	public static Student getStudentObject() {
		
		
		System.out.print("Enter Student name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Student age: ");
		int age = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Student grade: ");
		String grade = sc.nextLine();
		
		return new Student(name, age, grade);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", grade=" + grade + "]";
	}
	
	
	
}
