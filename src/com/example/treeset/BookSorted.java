package com.example.treeset;

import java.util.TreeSet;

public class BookSorted {

	public static void main(String[] args) {
		TreeSet<Book> bt = new TreeSet<>();
		TreeSet<Book> bt1 = new TreeSet<>();
		TreeSet<Book> bt2 = new TreeSet<>();
		bt.add(new Book("Core Java","Ravi"));
		bt.add(new Book("Adv Java","Hari"));
		bt.add(new Book("Spring Boot","Durgesh"));
		
		bt1.addAll(bt);
		bt2.addAll(bt);
		
		bt.forEach(System.out::println);
		System.out.println();
		bt1.forEach(System.out::println);
		System.out.println();
		bt2.forEach(System.out::println);
	}

}
