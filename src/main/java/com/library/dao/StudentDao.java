package com.library.dao;

import com.library.config.Database;
import com.library.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao implements StudentRepository {
    @Override
    public List<Student> findAll() {
        String sql = "SELECT * FROM students ORDER BY full_name";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            List<Student> students = new ArrayList<>();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setCode(rs.getString("code"));
                student.setFullName(rs.getString("full_name"));
                student.setClassName(rs.getString("class_name"));
                students.add(student);
            }
            return students;
        } catch (SQLException e) {
            throw new IllegalStateException("Không thể tải danh sách học sinh.", e);
        }
    }
}
