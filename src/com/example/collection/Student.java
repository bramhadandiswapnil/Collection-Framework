package com.example.collection;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Scanner;

public class Student implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3697790186230359604L;
	private Integer studentId;
	private String studentName;
	private Double studentFees;
	private LocalDate dateOfAdmission;

	

	public Student(Integer studentId, String studentName, Double studentFees, LocalDate dateOfAdmission) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentFees = studentFees;
		this.dateOfAdmission = dateOfAdmission;
	}

	public static Student getStudentObject() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student id :");
		Integer id = sc.nextInt();
		System.out.println("Enter student name :");
		String name = sc.nextLine();
		name = sc.nextLine();
		System.out.println("Enter student fees :");
		Double fees = sc.nextDouble();
		LocalDate doa = LocalDate.now();
		return new Student(id,name,fees,doa);
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentFees=" + studentFees
				+ ", dateOfAdmission=" + dateOfAdmission + "]";
	}

}
