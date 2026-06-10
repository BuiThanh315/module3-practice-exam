package com.library.controller;

import jakarta.servlet.http.HttpServletRequest;

public final class WebUtil {
    private WebUtil() {
    }

    public static String context(HttpServletRequest request, String path) {
        return request.getContextPath() + path;
    }

    public static void flash(HttpServletRequest request, String message) {
        request.getSession().setAttribute("flash", message);
    }
}
