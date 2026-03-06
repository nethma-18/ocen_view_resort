package com.oceanview.filter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AuthenticationFilter implements Filter {
    private static final List<String> PUBLIC_URLS = Arrays.asList(
        "/login", "/css/", "/js/", "/index.jsp", "/api/", "/gen_hash.jsp", "/test_db.jsp"
    );

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) 
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession(false);

        String path = request.getRequestURI().substring(request.getContextPath().length());

        if (isPublicResource(path) || (session != null && session.getAttribute("user") != null)) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }

    private boolean isPublicResource(String path) {
        if (path.equals("/") || path.equals("")) return true;
        for (String url : PUBLIC_URLS) {
            if (path.startsWith(url)) return true;
        }
        return false;
    }
}
