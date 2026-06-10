package com.library.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BorrowCard {
    private static final DateTimeFormatter VI_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private int id;
    private String borrowCode;
    private int bookId;
    private int studentId;
    private boolean borrowing;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private String bookName;
    private String studentName;
    private String className;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBorrowCode() {
        return borrowCode;
    }

    public void setBorrowCode(String borrowCode) {
        this.borrowCode = borrowCode;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public boolean isBorrowing() {
        return borrowing;
    }

    public void setBorrowing(boolean borrowing) {
        this.borrowing = borrowing;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getBorrowDateText() {
        return borrowDate == null ? "" : borrowDate.format(VI_DATE);
    }

    public String getReturnDateText() {
        return returnDate == null ? "" : returnDate.format(VI_DATE);
    }
}
