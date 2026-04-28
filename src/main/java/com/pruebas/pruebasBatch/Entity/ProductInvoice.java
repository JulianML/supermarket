package com.pruebas.pruebasBatch.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "product_invoice")
public class ProductInvoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invoice_id")
    private Long invoiceId;

    @Column(name = "original_invoice_id")
    private String originalInvoiceId;

    @Column(name = "branch")
    private String branch;

    @Column(name = "city")
    private String city;

    @Column(name = "customer_type")
    private String customerType;

    @Column(name = "gender")
    private String gender;

    @Column(name = "product_line")
    private String productLine;

    @Column(name = "unit_price")
    private String unitPrice;

    @Column(name = "quantity")
    private String quantity;

    @Column(name = "tax5")
    private String tax5;

    @Column(name = "sales")
    private String sales;

    @Column(name = "date")
    private String date;

    @Column(name = "time")
    private String time;

    @Column(name = "payment")
    private String payment;

    @Column(name = "cogs")
    private String cogs;

    @Column(name = "gross_margin_percentage")
    private String grossMarginPercentage;

    @Column(name = "gross_income")
    private String grossIncome;

    @Column(name = "rating")
    private String rating;

}
