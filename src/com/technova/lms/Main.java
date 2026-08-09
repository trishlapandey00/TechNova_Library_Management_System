package com.technova.lms;

import java.util.List;
import java.util.Scanner;

/**
 * TechNova Internship - Task 3: Library Management System
 * Console-based, menu-driven Java application.
 *
 * Features:
 *  - Add books, register members
 *  - Issue / return books
 *  - Display available and all books
 *  - Data persisted to data/books.txt and data/members.txt (bonus: file handling)
 */
public class Main {
    private static final String BOOKS_FILE = "data/books.txt";
    private static final String MEMBERS_FILE = "data/members.txt";

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager(BOOKS_FILE, MEMBERS_FILE);
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = readInt(sc, "Enter your choice: ");
            switch (choice) {
                case 1 -> addBook(sc, manager);
                case 2 -> displayAvailableBooks(manager);
                case 3 -> displayAllBooks(manager);
                case 4 -> registerMember(sc, manager);
                case 5 -> issueBook(sc, manager);
                case 6 -> returnBook(sc, manager);
                case 7 -> System.out.println("Exiting... Thank you for using TechNova LMS!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== TechNova Library Management System =====");
        System.out.println("1. Add Book");
        System.out.println("2. Display Available Books");
        System.out.println("3. Display All Books");
        System.out.println("4. Register Member");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Exit");
    }

    private static void addBook(Scanner sc, LibraryManager manager) {
        int id = readInt(sc, "Enter Book ID: ");
        if (manager.findBook(id) != null) {
            System.out.println("A book with this ID already exists.");
            return;
        }
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        manager.addBook(new Book(id, title, author, false, "-"));
        System.out.println("Book added successfully.");
    }

    private static void displayAvailableBooks(LibraryManager manager) {
        List<Book> books = manager.getAvailableBooks();
        if (books.isEmpty()) {
            System.out.println("No books currently available.");
            return;
        }
        System.out.println("\n--- Available Books ---");
        for (Book b : books) System.out.println(b);
    }

    private static void displayAllBooks(LibraryManager manager) {
        List<Book> books = manager.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No book records found.");
            return;
        }
        System.out.println("\n--- All Books ---");
        for (Book b : books) System.out.println(b);
    }

    private static void registerMember(Scanner sc, LibraryManager manager) {
        int id = readInt(sc, "Enter Member ID: ");
        if (manager.findMember(id) != null) {
            System.out.println("A member with this ID already exists.");
            return;
        }
        System.out.print("Enter Member Name: ");
        String name = sc.nextLine();
        manager.addMember(new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    private static void issueBook(Scanner sc, LibraryManager manager) {
        int bookId = readInt(sc, "Enter Book ID to issue: ");
        int memberId = readInt(sc, "Enter Member ID: ");
        if (manager.issueBook(bookId, memberId)) {
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Unable to issue book. Check the book/member ID or availability.");
        }
    }

    private static void returnBook(Scanner sc, LibraryManager manager) {
        int bookId = readInt(sc, "Enter Book ID to return: ");
        if (manager.returnBook(bookId)) {
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Unable to return book. Check the book ID or it may not be issued.");
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }
}
