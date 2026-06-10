package com.library.service;

import com.library.dao.BookDao;
import com.library.dao.BookRepository;
import com.library.dao.BorrowCardDao;
import com.library.dao.BorrowCardRepository;
import com.library.dao.StudentDao;
import com.library.dao.StudentRepository;
import com.library.model.Book;
import com.library.model.BorrowCard;
import com.library.model.Student;

import java.time.LocalDate;
import java.util.List;

public class LibraryService implements LibraryUseCase {
    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;
    private final BorrowCardRepository borrowCardRepository;

    public LibraryService() {
        this(new BookDao(), new StudentDao(), new BorrowCardDao());
    }

    public LibraryService(BookRepository bookRepository,
                          StudentRepository studentRepository,
                          BorrowCardRepository borrowCardRepository) {
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
        this.borrowCardRepository = borrowCardRepository;
    }

    @Override
    public List<Book> books() {
        return bookRepository.findAll();
    }

    @Override
    public Book book(int id) {
        return bookRepository.findById(id).orElseThrow(() -> new ValidationException("Không tìm thấy sách."));
    }

    @Override
    public List<Student> students() {
        return studentRepository.findAll();
    }

    @Override
    public void borrow(String borrowCode, String bookId, String studentId, String returnDate) {
        LocalDate today = LocalDate.now();
        BorrowCard card = new BorrowCard();
        card.setBorrowCode(Validators.borrowCode(borrowCode));
        card.setBookId(Validators.positiveInt(bookId, "Mã sách"));
        card.setStudentId(Validators.positiveInt(studentId, "Tên học sinh"));
        card.setBorrowDate(today);
        card.setReturnDate(Validators.returnDate(returnDate, today));
        borrowCardRepository.borrow(card);
    }

    @Override
    public List<BorrowCard> borrowingCards(String bookName, String studentName) {
        return borrowCardRepository.findBorrowing(bookName, studentName);
    }

    @Override
    public void returnBook(String id) {
        borrowCardRepository.returnBook(Validators.positiveInt(id, "Mã thẻ mượn"));
    }
}
