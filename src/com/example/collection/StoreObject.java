package com.example.collection;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class StoreObject {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		ArrayList<Student> s = new ArrayList<Student>();
		System.out.println("Enter the number of Student: ");
		int n = sc.nextInt();
		var file = new FileOutputStream("C:\\Users\\Vitthal Computers\\OneDrive\\Desktop\\file handling\\Student.txt");
		var write = new ObjectOutputStream(file);
		for (int i = 1; i <= n; i++) {
			s.add(Student.getStudentObject());
			write.writeObject(s);
		}

	}

}
