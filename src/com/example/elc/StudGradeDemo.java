package com.example.elc;

import java.util.Scanner;

import com.example.blc.StudGrade;

public class StudGradeDemo {

	public static void main(String[] args) {
		StudGrade sg = new StudGrade();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter student id: ");
		int id = sc.nextInt();
		System.out.print("Enter student name: ");
		String name = sc.nextLine();
		name = sc.nextLine();
		System.out.print("Enter student marks: ");
		int marks = sc.nextInt();
		
		sg.setStudentData(id, name, marks);
		sg.calculateGrade();
		
		System.out.println(sg.displayDetails());
		sc.close();
		

	}

}
