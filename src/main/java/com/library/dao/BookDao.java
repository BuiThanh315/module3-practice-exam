package com.library.dao;

import com.library.config.Database;
import com.library.model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookDao implements BookRepository {
    @Override
    public List<Book> findAll() {
        String sql = "SELECT * FROM books ORDER BY id";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            List<Book> books = new ArrayList<>();
            while (rs.next()) {
                books.add(map(rs));
            }
            return books;
        } catch (SQLException e) {
            throw new IllegalStateException("Không thể tải danh sách sách.", e);
        }
    }

    @Override
    public Optional<Book> findById(int id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Không thể tải sách.", e);
        }
    }

    private Book map(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setCode(rs.getString("code"));
        book.setName(rs.getString("name"));
        book.setAuthor(rs.getString("author"));
        book.setDescription(rs.getString("description"));
        book.setQuantity(rs.getInt("quantity"));
        return book;
    }
}
