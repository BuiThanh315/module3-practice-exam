package com.library.dao;

import com.library.model.Student;

import java.util.List;

public interface StudentRepository {
    List<Student> findAll();
}
