/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * LineItemRepository.java for managing LineItem entities in the Sales Guru application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.infrastructure.persistence;

import com.snhu.mscs.cs600.salesguru.domain.invoice.LineItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LineItemRepository extends JpaRepository<LineItem, Integer> {
    List<LineItem> findByInvoiceNumber(Integer invoiceNumber);
}
