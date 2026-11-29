/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * Invoice.java for modeling the invoice entity in the Sales Guru application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.domain.invoice;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;

@Entity
@Table(name = "invoice")
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invoice_number")
    private Integer invoiceNumber;

    @Column(name = "customer_number", nullable = false)
    private Long customerNumber;

    @Column(name = "representative_id", nullable = false)
    private Long representativeId;

    @Column(name = "date_of_sale", nullable = false)
    private LocalDate dateOfSale;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "line_items", columnDefinition = "integer[]", nullable = false)
    private Integer[] lineItems = new Integer[0];

    public Invoice() {
    }

    public Integer getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(Integer invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public Long getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(Long customerNumber) {
        this.customerNumber = customerNumber;
    }

    public Long getRepresentativeId() {
        return representativeId;
    }

    public void setRepresentativeId(Long representativeId) {
        this.representativeId = representativeId;
    }

    public LocalDate getDateOfSale() {
        return dateOfSale;
    }

    public void setDateOfSale(LocalDate dateOfSale) {
        this.dateOfSale = dateOfSale;
    }

    public Integer[] getLineItems() {
        return lineItems.clone();
    }

    public void setLineItems(Integer[] lineItems) {
        this.lineItems = lineItems == null ? new Integer[0] : lineItems.clone();
    }
}
