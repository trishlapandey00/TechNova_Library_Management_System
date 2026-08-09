package com.technova.lms;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all business logic for books and members, including
 * persistence to flat files (bonus: file handling requirement).
 */
public class LibraryManager {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final String booksFile;
    private final String membersFile;

    public LibraryManager(String booksFile, String membersFile) {
        this.booksFile = booksFile;
        this.membersFile = membersFile;
        loadBooks();
        loadMembers();
    }

    // ---------- Book operations ----------

    public void addBook(Book b) {
        books.add(b);
        saveBooks();
    }

    public Book findBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book b : books) {
            if (!b.isIssued()) available.add(b);
        }
        return available;
    }

    public boolean issueBook(int bookId, int memberId) {
        Book b = findBook(bookId);
        Member m = findMember(memberId);
        if (b == null || m == null || b.isIssued()) return false;
        b.issueTo(m.getName());
        saveBooks();
        return true;
    }

    public boolean returnBook(int bookId) {
        Book b = findBook(bookId);
        if (b == null || !b.isIssued()) return false;
        b.markReturned();
        saveBooks();
        return true;
    }

    private void saveBooks() {
        File file = new File(booksFile);
        File parent = file.getParentFile();
        if (parent != null) parent.mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (Book b : books) pw.println(b.toFileString());
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    private void loadBooks() {
        File file = new File(booksFile);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) books.add(Book.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }

    // ---------- Member operations ----------

    public void addMember(Member m) {
        members.add(m);
        saveMembers();
    }

    public Member findMember(int id) {
        for (Member m : members) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public List<Member> getAllMembers() {
        return members;
    }

    private void saveMembers() {
        File file = new File(membersFile);
        File parent = file.getParentFile();
        if (parent != null) parent.mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (Member m : members) pw.println(m.toFileString());
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    private void loadMembers() {
        File file = new File(membersFile);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) members.add(Member.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
    }
}
