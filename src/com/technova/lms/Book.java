package com.technova.lms;

/**
 * Represents a single library book, including its issue status.
 */
public class Book {
    private final int id;
    private final String title;
    private final String author;
    private boolean issued;
    private String issuedTo;

    public Book(int id, String title, String author, boolean issued, String issuedTo) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = issued;
        this.issuedTo = issuedTo;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }
    public String getIssuedTo() { return issuedTo; }

    public void issueTo(String memberName) {
        this.issued = true;
        this.issuedTo = memberName;
    }

    public void markReturned() {
        this.issued = false;
        this.issuedTo = "-";
    }

    public String toFileString() {
        return id + "," + title + "," + author + "," + issued + "," + issuedTo;
    }

    public static Book fromFileString(String line) {
        String[] p = line.split(",", -1);
        return new Book(Integer.parseInt(p[0]), p[1], p[2], Boolean.parseBoolean(p[3]), p[4]);
    }

    @Override
    public String toString() {
        String status = issued ? "Issued to " + issuedTo : "Available";
        return String.format("ID: %-5d | Title: %-25s | Author: %-20s | Status: %s", id, title, author, status);
    }
}
