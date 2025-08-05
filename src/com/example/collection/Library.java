package com.example.collection;

import java.util.Scanner;
import java.util.Vector;

public class Library {

	public void displayAvailableBooks(Vector<Book> v) {
		v.forEach(System.out::println);
	}

	public void issueBook(Vector<Book> v, Scanner sc) {
		System.out.println("Enter Book id which for Book issue :");
		int id = sc.nextInt();
		boolean found = false;

		Book b = null;
		for (Book a : v) {
			if (a.id() == id) {

				System.out.println("Issued: " + a);
				b=a;
			}
		}
		if (b != null) {
			v.remove(b);
		}
		else {
			System.out.println("not");
		}

	}

	public void searchBook(Vector<Book> v, Scanner sc) {
		System.out.println("Enter keyword to search by title or author: ");
		String key = sc.nextLine();
		key = sc.nextLine();
		boolean found = false;
		for (Book x : v) {
			if (x.author().equalsIgnoreCase(key) || x.title().equalsIgnoreCase(key)) {
				System.out.println(x);
				found = true;
			}
		}
		if (!found) {
			System.out.println("Not");
		}
	}
}
