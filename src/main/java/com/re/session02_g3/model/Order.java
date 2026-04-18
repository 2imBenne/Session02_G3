package com.re.session02_g3.model;

import java.math.BigDecimal;
import java.util.Date;

public class Order {
    private final String orderCode;
    private final String productName;
    private final BigDecimal totalAmount;
    private final Date orderDate;

    public Order(String orderCode, String productName, BigDecimal totalAmount, Date orderDate) {
        this.orderCode = orderCode;
        this.productName = productName;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public Date getOrderDate() {
        return orderDate;
    }
}
