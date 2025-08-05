package com.example.multithreading;

public class Course {

	int courseId;
	String courseName;
	double courseFee;

	public Course(int courseId, String courseName, double courseFee) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.courseFee = courseFee;
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public double getCorseFee() {
		return courseFee;
	}

	public void setCorseFee(double corseFee) {
		this.courseFee = corseFee;
	}

	@Override
	public String toString() {
		return "Available Courses:\n" + courseId + ". " + courseName + " - Fee: Rs." + courseFee;
	}

}
