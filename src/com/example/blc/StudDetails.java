package com.example.blc;
import java.util.*;
public class StudDetails {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter student roll no: ");
		int r = sc.nextInt();
		System.out.print("Enter student name: ");
		String name = sc.nextLine();
		name = sc.nextLine();
		System.out.print("Enter student fees: ");
		double fees = sc.nextDouble();
		
		
		System.out.println(Student.getStudentDetails(r, name, fees));
		sc.close();

	}

}
