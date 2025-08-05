package com.example.map;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Scanner;

import com.example.collection.Student;


public class SerializationHashset {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		HashSet<Student> hs = new HashSet<>();

		int choice = sc.nextInt();
		String path = "C:\\Users\\Vitthal Computers\\OneDrive\\Desktop\\file handling\\file.txt";

		// Serialization
		if (choice == 1) {
			var fos = new FileOutputStream(path);
			var oos = new ObjectOutputStream(fos);
			

			hs.add(Student.getStudentObject());

			try (oos; fos) {
				oos.writeObject(hs);
				System.out.println("Stored successfully..");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		// De-Serialization
		else if (choice == 2) {

			try {
				var fis = new FileInputStream(path);
				var ois = new ObjectInputStream(fis);
				hs.addAll((HashSet<Student>) ois.readObject());
				hs.forEach(System.out::println);
				
			} catch (Exception e) {

				e.printStackTrace();
			}
		

		}
		sc.close();

	}
}
