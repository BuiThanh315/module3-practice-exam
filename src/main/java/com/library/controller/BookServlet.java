package com.library.controller;

import com.library.service.LibraryService;
import com.library.service.LibraryUseCase;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    private final LibraryUseCase libraryService = new LibraryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("books", libraryService.books());
        request.getRequestDispatcher("/WEB-INF/views/library/books.jsp").forward(request, response);
    }
}
