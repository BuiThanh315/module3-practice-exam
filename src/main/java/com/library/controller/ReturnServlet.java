package com.library.controller;

import com.library.service.LibraryService;
import com.library.service.LibraryUseCase;
import com.library.service.ValidationException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/return")
public class ReturnServlet extends HttpServlet {
    private final LibraryUseCase libraryService = new LibraryService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            libraryService.returnBook(request.getParameter("id"));
            WebUtil.flash(request, "Trả sách thành công.");
        } catch (ValidationException | IllegalStateException e) {
            WebUtil.flash(request, e.getMessage());
        }
        response.sendRedirect(WebUtil.context(request, "/borrowed"));
    }
}
