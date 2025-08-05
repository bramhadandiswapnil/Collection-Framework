package com.example.multithreading;

public class Student {

	String name;
	EducationInstitute institute;

	public Student(String name, EducationInstitute institute) {
		super();
		this.name = name;
		this.institute = institute;
	}

	public void viewCoursesAndFees() {
		for (Course inst : institute.getCourses()) {
			System.out.println(inst.courseId + ". " + inst.courseName + " - Fee: Rs." + inst.courseFee);
		}
	}

	public void viewOffers() {
		System.out.println("Ongoing Offers: ");
		for (Offer off : institute.getOffers()) {
			System.out.println(off.getOfferText());
		}
	}

	public void enrollInCourse(int courseId) {
		institute.enrollStudentInCourse(courseId, name);
	}
}
