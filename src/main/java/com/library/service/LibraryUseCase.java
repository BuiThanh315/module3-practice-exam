package com.library.service;

import com.library.model.Book;
import com.library.model.BorrowCard;
import com.library.model.Student;

import java.util.List;

public interface LibraryUseCase {
    List<Book> books();

    Book book(int id);

    List<Student> students();

    void borrow(String borrowCode, String bookId, String studentId, String returnDate);

    List<BorrowCard> borrowingCards(String bookName, String studentName);

    void returnBook(String id);
}
