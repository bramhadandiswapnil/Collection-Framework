package com.example.lab_day8;

import java.util.Scanner;

public class StudentDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number of objects you wants:");
		int noOfObjects = sc.nextInt();
		
		for(int i = 1; i <= noOfObjects; i++) {
			Student s = Student.getStudentObject();
			System.out.println(s);
		}
		
		sc.close();

	}

}
