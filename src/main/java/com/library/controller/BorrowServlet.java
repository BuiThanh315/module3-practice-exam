package com.library.controller;

import com.library.model.Book;
import com.library.service.LibraryService;
import com.library.service.LibraryUseCase;
import com.library.service.ValidationException;
import com.library.service.Validators;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/borrow")
public class BorrowServlet extends HttpServlet {
    private final LibraryUseCase libraryService = new LibraryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer bookId = parseId(request.getParameter("bookId"));
        if (bookId == null) {
            response.sendRedirect(WebUtil.context(request, "/books"));
            return;
        }
        Book book = libraryService.book(bookId);
        if (book.getQuantity() <= 0) {
            WebUtil.flash(request, "Lỗi !!!! Cuốn sách này tạm thời đã cho mượn hết, vui lòng chọn sách khác");
            response.sendRedirect(WebUtil.context(request, "/books"));
            return;
        }
        showForm(request, response, book);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            libraryService.borrow(
                    request.getParameter("borrowCode"),
                    request.getParameter("bookId"),
                    request.getParameter("studentId"),
                    request.getParameter("returnDate"));
            WebUtil.flash(request, "Mượn sách thành công.");
            response.sendRedirect(WebUtil.context(request, "/books"));
        } catch (ValidationException | IllegalStateException e) {
            request.setAttribute("error", e.getMessage());
            Integer bookId = parseId(request.getParameter("bookId"));
            if (bookId == null) {
                response.sendRedirect(WebUtil.context(request, "/books"));
                return;
            }
            showForm(request, response, libraryService.book(bookId));
        }
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, Book book)
            throws ServletException, IOException {
        request.setAttribute("book", book);
        request.setAttribute("students", libraryService.students());
        request.setAttribute("borrowDate", LocalDate.now());
        request.setAttribute("borrowDateText", Validators.formatDate(LocalDate.now()));
        request.getRequestDispatcher("/WEB-INF/views/library/borrow.jsp").forward(request, response);
    }

    private Integer parseId(String value) {
        try {
            return value == null ? null : Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
