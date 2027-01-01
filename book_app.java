package com.example.task2book;

public class book_app {

    public static void main(String[] args) {

        // Create Book objects
        Book b1 = new Book("Java Programming", "Arun", 240);
        Book b2 = new Book("Python Basics", "Kumar", 350);
        Book b3 = new Book("Data Structures", "Ravi", 400);

        // Store books in array
        Book[] books = {b1, b2, b3};

        int totalPages = 0;
        int count = 0;

        // Loop through books
        for (Book book : books) {

            System.out.println(book.summary());

            totalPages = totalPages + book.getPages();

            if (book.getPages() > 300) {
                count++;
            }
        }

        // Display results
        System.out.println("Total Pages: " + totalPages);

        System.out.println("Books above 300 pages: " + count);
    }
}