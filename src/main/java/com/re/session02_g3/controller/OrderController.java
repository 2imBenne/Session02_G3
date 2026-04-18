package com.re.session02_g3.controller;

import com.re.session02_g3.model.Order;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Controller
public class OrderController {

    @GetMapping("/orders")
    public String viewOrders(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }

        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        request.setAttribute("orders", buildFakeOrders());
        incrementTotalViewCount(request.getServletContext());
        return "orders";
    }

    private void incrementTotalViewCount(ServletContext application) {
        synchronized (application) {
            Integer count = (Integer) application.getAttribute("totalViewCount");
            if (count == null) {
                count = 0;
            }
            count++;
            application.setAttribute("totalViewCount", count);
        }
    }

    private List<Order> buildFakeOrders() {
        return List.of(
                new Order("DH001", "Ban phim co", new BigDecimal("1290000"), toDate(2026, 4, 12)),
                new Order("DH002", "Chuot gaming", new BigDecimal("790000"), toDate(2026, 4, 13)),
                new Order("DH003", "Man hinh 24 inch", new BigDecimal("3590000"), toDate(2026, 4, 14)),
                new Order("DH004", "Tai nghe bluetooth", new BigDecimal("1490000"), toDate(2026, 4, 15))
        );
    }

    private Date toDate(int year, int month, int day) {
        return Date.from(
                LocalDate.of(year, month, day)
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
        );
    }
}
