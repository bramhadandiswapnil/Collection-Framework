package com.example.lab_day11;

public class StudentGradeCalculator {

	public static void main(String[] args) {
		Student s = new Student("Swapnil", 95);
		
		
		System.out.println(CalculateStudentGrade.calculateGrade(s));
		
		s.setMarks(78);
		s.setName("Nilesh");
		System.out.println(CalculateStudentGrade.calculateGrade(s));
		s.setMarks(60);
		s.setName("Prem");
		System.out.println(CalculateStudentGrade.calculateGrade(s));
	}

}
