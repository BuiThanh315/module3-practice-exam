package com.library.dao;

import com.library.model.BorrowCard;

import java.util.List;

public interface BorrowCardRepository {
    void borrow(BorrowCard card);

    List<BorrowCard> findBorrowing(String bookName, String studentName);

    void returnBook(int id);
}
