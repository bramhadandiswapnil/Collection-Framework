package com.example.collection;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class RetrieveObject {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		var file = new FileInputStream("C:\\Users\\Vitthal Computers\\OneDrive\\Desktop\\file handling\\Student.txt");
		var read = new ObjectInputStream(file);
		
		ArrayList<Student> s = new ArrayList<Student>();
		s.addAll((ArrayList<Student>) read.readObject());
		
		s.forEach(System.out::println);
	}

}
