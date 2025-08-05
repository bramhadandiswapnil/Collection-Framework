package com.example.lab_day11;

public class CalculateStudentGrade {

	public static StudentGrade calculateGrade(Student s) {
		
		if(s.getMarks() > 90) {
			return new StudentGrade(s, 'A');	
		}
		else if(s.getMarks() >= 75) {
			return new StudentGrade(s,'B');
		}
		else if(s.getMarks() >= 60) {
			return new StudentGrade(s,'C');
		}
		else {
			return new StudentGrade(s,'F');
		}
	}
}
