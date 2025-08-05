package com.example.treeset;

public record Book(String name,String author) implements Comparable<Book> {

	@Override
	public int compareTo(Book b2) {
		
		return this.name().compareTo(b2.name());
	}

}
