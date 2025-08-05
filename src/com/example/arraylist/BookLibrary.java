package com.example.arraylist;

import java.util.Scanner;

public class BookLibrary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Library l = new Library();
		while (true) {
			System.out.println(
					"1. Add Book\n2. Display Books\n3. Update Quantity\n4. Delete Book\n5. Exit\nChoose an option:");
			int opt = sc.nextInt();
			switch (opt) {
			case 1 -> {
				System.out.println("Enter Title: ");
				String title = sc.nextLine();
				title = sc.nextLine();
				System.out.println("Enter Author: ");
				String author = sc.nextLine();
				// author = sc.nextLine();
				System.out.println("Enter ISBN: ");
				long isbn = sc.nextLong();
				System.out.println("Enter Price: ");
				double price = sc.nextDouble();
				System.out.println("Enter Quantity: ");
				int quantity = sc.nextInt();
				Book b = new Book(title, author, isbn, price, quantity);
				l.addBook(b);
			}

			case 2 -> {
				l.displayAllBooks();
			}
			case 3 -> {
				System.out.println("Enter ISBN: ");
				long isBn = sc.nextLong();
				l.updateBookQuantityByISBN(isBn, sc);
			}
			case 4 -> {
				System.out.println("Enter Book Title :");
				String t = sc.nextLine();
				t = sc.nextLine();
				l.deleteBookByTitle(t);
			}
			case 5 -> {
				System.out.println("Exiting from the Application. Thank you!!!");
			}
			default -> {
				System.out.println("Invalid choice");
			}
			}
		}
	}

}
