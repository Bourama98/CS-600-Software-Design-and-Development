/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * InvoiceDetailsService.java for providing invoice details and calculations.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.application;

import com.snhu.mscs.cs600.salesguru.domain.item.Item;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.ItemRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.LineItemRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class InvoiceDetailsService {
    private final LineItemRepository lineItemRepository;
    private final ItemRepository itemRepository;

    public InvoiceDetailsService(
            LineItemRepository lineItemRepository,
            ItemRepository itemRepository) {

        this.lineItemRepository = lineItemRepository;
        this.itemRepository = itemRepository;
    }

    public record InvoiceLineDetail(
            Integer itemNumber,
            String description,
            Integer quantity,
            Float retailPrice,
            Float discount,
            BigDecimal grossAmount
    ) {}
   /**
     * Retrieves the invoice line details for a given invoice number.
     *
     * @param invoiceNumber The invoice number for which to retrieve line details.
     * @return A list of InvoiceLineDetail objects containing item details and calculations.
     * @throws IllegalStateException if an item associated with a line item is not found.
     */
    @Transactional(readOnly = true)
    public List<InvoiceLineDetail> getInvoiceLines(
            Integer invoiceNumber) {

        return lineItemRepository.findByInvoiceNumber(invoiceNumber)
                .stream()
                .map(line -> {

                    Item item = itemRepository
                            .findById(line.getItemNumber())
                            .orElseThrow(() ->
                                    new IllegalStateException(
                                            "Item not found: "
                                                    + line.getItemNumber()));
                    BigDecimal retailPrice = BigDecimal.valueOf(
                            item.getRetail().doubleValue()
                    );

                    BigDecimal gross = retailPrice.multiply(
                            BigDecimal.valueOf(line.getQuantity())
                    );


                    return new InvoiceLineDetail(
                            item.getItemNumber(),
                            item.getDescription(),
                            line.getQuantity(),
                            item.getRetail(),
                            line.getDiscount(),
                            gross
                    );
                })
                .toList();
    }
   /**
     * Calculates the gross total for a given invoice number.
     *
     * @param invoiceNumber The invoice number for which to calculate the gross total.
     * @return The gross total as a BigDecimal.
     */
    @Transactional(readOnly = true)
    public BigDecimal getInvoiceGrossTotal(
            Integer invoiceNumber) {

        return getInvoiceLines(invoiceNumber)
                .stream()
                .map(InvoiceLineDetail::grossAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
