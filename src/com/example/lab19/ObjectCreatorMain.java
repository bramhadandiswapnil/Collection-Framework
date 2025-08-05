package com.example.lab19;

import java.util.Scanner;

public class ObjectCreatorMain {

	public static void main(String[] args) {
	
		ObjectCreator<Integer, String, Student> obj = (id, name) ->
		{
			Student s1 = new Student(id, name);
			return s1;
		};
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter id : ");
		int id = Integer.parseInt(sc.nextLine());
		System.out.print("Enter name : ");
		String name = sc.nextLine();
		
		Student st = (Student) obj.create(id, name);
		System.out.println(st);
		
		System.out.print("Enter the updated name : ");
		String updatedName = sc.nextLine();
		
//		Consumer <String> cons = str -> System.out.println(str.replace(st.getName(name), updatedName));
		
		st.updateName(str -> 
		System.out.println(str.replace(st.getName(), updatedName)));
		
		sc.close();	
	}

}
