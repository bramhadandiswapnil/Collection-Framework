package com.example.multithreading;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		Course course[] = { new Course(1, "Mathematics", 1000.0), new Course(2, "Science", 1200.0),
				new Course(3, "English", 900.0) };
		Offer offer[] = { new Offer("Special discount: Get 20% off on all courses!"),
				new Offer("Limited time offer: Enroll in any two courses and get one course free!") };

		EducationInstitute eI = new EducationInstitute(course, offer);

		Student s1 = new Student("Virat", eI);
		Thread t = new Thread() {
			@Override
			public void run() {
				s1.viewCoursesAndFees();
				s1.viewOffers();
				s1.enrollInCourse(1);
			}
		};
		Student s2 = new Student("Dhoni", eI);
		Thread t1 = new Thread() {
			@Override
			public void run() {
				s2.viewCoursesAndFees();
				s2.viewOffers();
				s2.enrollInCourse(2);
			}
		};

		t.start();
		t.join();
		t1.start();

	}
}
