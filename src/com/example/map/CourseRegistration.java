package com.example.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class CourseRegistration {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashMap<String,List<String>> crs = new HashMap<>();

		while(true) {
		System.out.println("--- Course Registration Menu ---");
		System.out.println("1. Register student to course");
		System.out.println("2. View course-wise student list");
		System.out.println("3. Remove student from course");
		System.out.println("4. Exit");
		System.out.print("Enter your choice: ");
		int c = sc.nextInt();
		switch(c) {
		case 1 ->{
			System.out.print("Enter course name: ");
			String cName = sc.nextLine();
			cName = sc.nextLine();
			System.out.print("Enter student name: ");
			String  sName = sc.nextLine();
			
			crs.computeIfAbsent(sName, v->new ArrayList<>()).add(sName);
			System.out.println(sName+" registered to "+cName);
		}
		case 2 ->{
			System.out.println("Course → Students List:");
			crs.forEach((k,v)->System.out.println(k+" -> "+v));
		}
		case 3 ->{
			System.out.print("Enter course name: ");
			String course = sc.nextLine();
			course = sc.nextLine();
			System.out.print("Enter student name to remove: ");
			String name = sc.nextLine();
			crs.computeIfPresent(course, (k,v)->
			{
				if(v.remove(name)) {
					System.out.println(v+" : has removed from "+k);
				}
				else {
					System.out.println("Student not found");
				}
			
				return null;
			});
			
		}
		case 4 ->{
			System.out.println("Exiting Course Registration System.");
			return;
		}
		default ->{
			System.out.println("Invalid choice..");
		}
		}
		
		
		}
		
	}

}
