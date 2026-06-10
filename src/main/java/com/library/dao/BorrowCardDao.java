package com.library.dao;

import com.library.config.Database;
import com.library.model.BorrowCard;
import com.library.service.ValidationException;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowCardDao implements BorrowCardRepository {
    @Override
    public void borrow(BorrowCard card) {
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int quantity = currentQuantity(connection, card.getBookId());
                if (quantity <= 0) {
                    throw new ValidationException("Lỗi !!!! Cuốn sách này tạm thời đã cho mượn hết, vui lòng chọn sách khác");
                }
                insertCard(connection, card);
                updateBookQuantity(connection, card.getBookId(), -1);
                connection.commit();
            } catch (RuntimeException | SQLException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Không thể tạo thẻ mượn sách. Vui lòng kiểm tra mã mượn sách không bị trùng.", e);
        }
    }

    @Override
    public List<BorrowCard> findBorrowing(String bookName, String studentName) {
        String sql = """
                SELECT bc.*, b.name AS book_name, s.full_name AS student_name, s.class_name
                FROM borrow_cards bc
                JOIN books b ON b.id = bc.book_id
                JOIN students s ON s.id = bc.student_id
                WHERE (? IS NULL OR b.name LIKE ?)
                  AND (? IS NULL OR s.full_name LIKE ?)
                ORDER BY bc.borrowing DESC, bc.borrow_date DESC, bc.id DESC
                """;
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String bookKeyword = blankToNull(bookName);
            String studentKeyword = blankToNull(studentName);
            statement.setString(1, bookKeyword);
            statement.setString(2, like(bookKeyword));
            statement.setString(3, studentKeyword);
            statement.setString(4, like(studentKeyword));
            try (ResultSet rs = statement.executeQuery()) {
                List<BorrowCard> cards = new ArrayList<>();
                while (rs.next()) {
                    cards.add(mapJoined(rs));
                }
                return cards;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Không thể tải danh sách sách đang mượn.", e);
        }
    }

    @Override
    public void returnBook(int id) {
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);
            try {
                Integer bookId = borrowingBookId(connection, id);
                if (bookId == null) {
                    throw new ValidationException("Không tìm thấy thẻ mượn đang hoạt động.");
                }
                try (PreparedStatement statement = connection.prepareStatement(
                        "UPDATE borrow_cards SET borrowing = FALSE WHERE id = ?")) {
                    statement.setInt(1, id);
                    statement.executeUpdate();
                }
                updateBookQuantity(connection, bookId, 1);
                connection.commit();
            } catch (RuntimeException | SQLException e) {
                connection.rollback();
                throw e;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Không thể trả sách.", e);
        }
    }

    private int currentQuantity(Connection connection, int bookId) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT quantity FROM books WHERE id = ? FOR UPDATE")) {
            statement.setInt(1, bookId);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    throw new ValidationException("Không tìm thấy sách.");
                }
                return rs.getInt("quantity");
            }
        }
    }

    private Integer borrowingBookId(Connection connection, int id) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT book_id FROM borrow_cards WHERE id = ? AND borrowing = TRUE FOR UPDATE")) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? rs.getInt("book_id") : null;
            }
        }
    }

    private void insertCard(Connection connection, BorrowCard card) throws SQLException {
        String sql = """
                INSERT INTO borrow_cards(borrow_code, book_id, student_id, borrowing, borrow_date, return_date)
                VALUES (?, ?, ?, TRUE, ?, ?)
                """;
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, card.getBorrowCode());
            statement.setInt(2, card.getBookId());
            statement.setInt(3, card.getStudentId());
            statement.setDate(4, Date.valueOf(card.getBorrowDate()));
            statement.setDate(5, Date.valueOf(card.getReturnDate()));
            statement.executeUpdate();
        }
    }

    private void updateBookQuantity(Connection connection, int bookId, int delta) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "UPDATE books SET quantity = quantity + ? WHERE id = ?")) {
            statement.setInt(1, delta);
            statement.setInt(2, bookId);
            statement.executeUpdate();
        }
    }

    private BorrowCard mapJoined(ResultSet rs) throws SQLException {
        BorrowCard card = new BorrowCard();
        card.setId(rs.getInt("id"));
        card.setBorrowCode(rs.getString("borrow_code"));
        card.setBookId(rs.getInt("book_id"));
        card.setStudentId(rs.getInt("student_id"));
        card.setBorrowing(rs.getBoolean("borrowing"));
        card.setBorrowDate(rs.getDate("borrow_date").toLocalDate());
        card.setReturnDate(rs.getDate("return_date").toLocalDate());
        card.setBookName(rs.getString("book_name"));
        card.setStudentName(rs.getString("student_name"));
        card.setClassName(rs.getString("class_name"));
        return card;
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private String like(String value) {
        return value == null ? null : "%" + value + "%";
    }
}
