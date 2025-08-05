package com.example.collection;

import java.util.Scanner;
import java.util.Vector;

public class LibraryManagement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vector<Book> l = new Vector<Book>();
		l.add(new Book(101, "Core Java", "Mr James"));
		l.add(new Book(102, "Adv Java", "Mr Robert"));
		l.add(new Book(103, "Head First Java", "Miss Kathy Sierra"));
		l.add(new Book(104, "Programming in C", "Mr Denis"));
		System.out.println("Select from the Menu :");
		System.out.println("1) Display Books Available in the Library :\n" + "2) Search a Book in the Library :\n"
				+ "3) Issue a Book from the Library :\n" + "4) Exit from the application :");
		int c;
		do {
			System.out.println("Please Enter your Choice :");
			c = sc.nextInt();
			Library lib = new Library();
			switch (c) {
			case 1:
				lib.displayAvailableBooks(l);
				break;
			case 2:
				lib.searchBook(l, sc);
				break;
			case 3:
				lib.issueBook(l, sc);
				break;
			case 4:
				System.out.println("Thank you for Visiting..");
				break;
			default:
				System.out.println("Invalid choice");
			}
		} while (c != 4);

	}

}
