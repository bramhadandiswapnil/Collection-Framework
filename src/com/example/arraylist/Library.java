package com.example.arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Library {

	private ArrayList<Book> books;

	public Library() {
		books = new ArrayList<>();
	}

	public void addBook(Book book) {

		if(this.searchBookByISBN(book.getIsbn()) != null) {
			System.out.println("already exits..");
		}
		else
		{
			books.add(book);
			System.out.println("Successfully added");
		}

	}

	private Book searchBookByISBN(long isbn) {
        
		for (Book b : books) {
			if (b.getIsbn() == isbn) {
				return b;
			}
		}
		return null;
	}

	public void displayAllBooks() {
		for(Book b : books) {
			System.out.println(b.displayBook());
		}
	}

	public void updateBookQuantityByISBN(long isbn, Scanner sc) {
		for (Book b : books) {
			if (b.getIsbn() == isbn) {
				System.out.println("Enter new Quantity: ");
				int q = sc.nextInt();
				if (q < 0) {
					System.out.println("Invalid quantity.");
				} else {
					b.setQuantity(q);
					System.out.println("Quantity updated successfully.new quantity = " + q);
				}
			}
		}
	}

	public void deleteBookByTitle(String title) {
		if (title.isBlank() || title.equalsIgnoreCase("null")) {
			System.out.println("Book Title cannot be blank");
		}
		Iterator<Book> it = books.iterator();
		while (it.hasNext()) {
			Book b = it.next();
			if (b.getTitle().equals(title)) {
				System.out.println(b.getTitle() + " book has removed successfully...");
				it.remove();
			}
		}
	}

}
