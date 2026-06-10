package com.library.controller;

import com.library.service.LibraryService;
import com.library.service.LibraryUseCase;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/borrowed")
public class BorrowedServlet extends HttpServlet {
    private final LibraryUseCase libraryService = new LibraryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String bookName = request.getParameter("bookName");
        String studentName = request.getParameter("studentName");
        request.setAttribute("bookName", bookName);
        request.setAttribute("studentName", studentName);
        request.setAttribute("cards", libraryService.borrowingCards(bookName, studentName));
        request.getRequestDispatcher("/WEB-INF/views/library/borrowed.jsp").forward(request, response);
    }
}
