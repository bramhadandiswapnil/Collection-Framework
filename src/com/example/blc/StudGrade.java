/*A BLC (Business Logic Class) called Student is given to you.
Instance Variables:
studentId :int
studentName : String
marks: int
grade: char
method : calculateGrade():public:void

Create a method public void setStudentData() with the parameters: studentId,
studentName, marks.
Note that grade is not set through method because it is a calculated value.
Methods :
displayDetails(): This method should return a String with the details of the student in the
following format:
Student [name=John Smith, studentId=123, marks=95, grade=A]
calculateGrade(): This is a public method that calculates the grade based on the marks that
is set.
If marks is above 90, grade is set to A.
If marks is between 81 and 90, grade is set to B,
if marks is between 71 and 80, grade is set to C,
if marks is between 61 and 70, grade is set to D,
if marks is less than 61, grade is set to E.
Use this method when you need to set or reset grade.
An ELC(Executable Logic class) Tester with main method is given to you to test your code.*/
package com.example.blc;

public class StudGrade {

	int studentId;
	String studentName;
	int marks;
	char grade;
	static String clg = "NIT";
	static String course ="Java";
	
	public void setStudentData(int id, String n,int m) {
		studentId = id;
		studentName = n;
		marks = m;	
		
	}
	public void calculateGrade(){
		if(marks > 90) {
			grade = 'A';
		}
		else if(marks > 80 && marks <= 90) {
			grade = 'B';
		}
		else if(marks > 70 && marks <= 80) {
			grade = 'C';
		}
		else if(marks > 60 && marks <= 70) {
			grade = 'D';
		}
		else {
			grade = 'E';
		}
	}
	public String displayDetails() {
		
		return "Student details:\n"+"The student id is: "+studentId+"\n"+"Student name is: "+studentName+"\n"+"Student marks are: "+marks+"\n"+"Student Grade is: "+grade+"\n"+"The college name is "+clg+"\n"+"Course: "+course;
	}
}
