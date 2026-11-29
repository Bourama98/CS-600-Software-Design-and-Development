/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * SalesOrderService.java for providing business logic for sales order processing.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.application;

import com.snhu.mscs.cs600.salesguru.domain.invoice.Invoice;
import com.snhu.mscs.cs600.salesguru.domain.invoice.LineItem;
import com.snhu.mscs.cs600.salesguru.domain.item.Item;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.InvoiceRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.ItemRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.LineItemRepository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SalesOrderService {

    private final ItemRepository itemRepository;
    private final InvoiceRepository invoiceRepository;
    private final LineItemRepository lineItemRepository;
    private final JdbcTemplate jdbcTemplate;

    public SalesOrderService(
            ItemRepository itemRepository,
            InvoiceRepository invoiceRepository,
            LineItemRepository lineItemRepository,
            @Qualifier("dataSource") DataSource businessDataSource) {

        this.itemRepository = itemRepository;
        this.invoiceRepository = invoiceRepository;
        this.lineItemRepository = lineItemRepository;
        this.jdbcTemplate = new JdbcTemplate(businessDataSource);
    }

    public record LineItemRequest(
            Integer itemNumber,
            Integer quantity,
            Float discount
    ) {}

    public record InvoiceLineDetail(
            Integer lineItemId,
            Integer itemNumber,
            String description,
            Integer quantity,
            BigDecimal retailPrice,
            Float discount,
            BigDecimal grossAmount
    ) {}

    // Save a new item.
    @Transactional
    public Item createItem(String description,
                           Float cost, Float retail) {

        if (description == null || description.isBlank()
                || description.length() > 128) {
            throw new IllegalArgumentException(
                    "Item description must contain 1 to 128 characters");
        }

        validatePrice(cost, "Cost");
        validatePrice(retail, "Retail price");

        Item item = new Item();
        item.setDescription(description);
        item.setCost(cost);
        item.setRetail(retail);

        return itemRepository.save(item);
    }
    /**
     * Retrieve all items from the database.
     *
     * @return List of Item objects representing all items in the database.
     */
    @Transactional(readOnly = true)
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
    /**
     * Retrieve a specific item by its item number.
     *
     * @param itemNumber The unique identifier of the item.
     * @return The Item object corresponding to the provided item number.
     * @throws IllegalArgumentException if the item does not exist.
     */
    @Transactional(readOnly = true)
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
    /**
     * Retrieve a specific item by its item number.
     *
     * @param itemNumber The unique identifier of the item.
     * @return The Item object corresponding to the provided item number.
     * @throws IllegalArgumentException if the item does not exist.
     */
    @Transactional(readOnly = true)
    public List<Invoice> getInvoicesForCompany(Long customerNumber) {
        return invoiceRepository.findByCustomerNumber(customerNumber);
    }

    /**
     * Create a new invoice with associated line items.
     *
     * @param customerNumber The customer number for the invoice.
     * @param representativeId The representative ID associated with the invoice.
     * @param dateOfSale The date of sale for the invoice.
     * @param requestedLines A list of LineItemRequest objects representing the line items.
     * @return The created Invoice object.
     * @throws IllegalArgumentException if any validation fails.
     */
    @Transactional
    public Invoice createInvoice(
            Long customerNumber,
            Long representativeId,
            LocalDate dateOfSale,
            List<LineItemRequest> requestedLines) {

        if (customerNumber == null
                || representativeId == null
                || dateOfSale == null
                || requestedLines == null
                || requestedLines.isEmpty()) {

            throw new IllegalArgumentException(
                    "Complete invoice information is required");
        }

        if (!companyExists(customerNumber)) {
            throw new IllegalArgumentException(
                    "Company does not exist: " + customerNumber);
        }

        if (!representativeBelongsToCompany(
                representativeId, customerNumber)) {

            throw new IllegalArgumentException(
                    "Representative does not belong to the company");
        }

        // Validate everything before saving the invoice.
        for (LineItemRequest request : requestedLines) {

            if (request == null
                    || request.itemNumber() == null
                    || request.quantity() == null
                    || request.quantity() <= 0) {

                throw new IllegalArgumentException(
                        "Each line requires an item and positive quantity");
            }

            if (request.discount() != null
                    && !Float.isFinite(request.discount())) {
                throw new IllegalArgumentException(
                        "Discount must be a finite number");
            }

            if (!itemRepository.existsById(request.itemNumber())) {
                throw new IllegalArgumentException(
                        "Item does not exist: " + request.itemNumber());
            }
        }

        Invoice invoice = new Invoice();
        invoice.setCustomerNumber(customerNumber);
        invoice.setRepresentativeId(representativeId);
        invoice.setDateOfSale(dateOfSale);
        invoice.setLineItems(new Integer[0]);

        invoice = invoiceRepository.saveAndFlush(invoice);

        List<Integer> lineIds = new ArrayList<>();

        for (LineItemRequest request : requestedLines) {

            LineItem line = new LineItem();
            line.setInvoiceNumber(invoice.getInvoiceNumber());
            line.setItemNumber(request.itemNumber());
            line.setQuantity(request.quantity());
            line.setDiscount(request.discount());

            line = lineItemRepository.save(line);
            lineIds.add(line.getLineItemId());
        }

        // Maintain the original integer[] column.
        invoice.setLineItems(lineIds.toArray(new Integer[0]));

        return invoiceRepository.saveAndFlush(invoice);
    }
    /**
     * Retrieve detailed information for a specific invoice, including line items and their associated item details.
     *
     * @param invoiceNumber The unique identifier of the invoice.
     * @return A list of InvoiceLineDetail objects containing detailed information for each line item in the invoice.
     * @throws IllegalArgumentException if the invoice does not exist.
     * @throws IllegalStateException if any line item or associated item has invalid data.
     */
    @Transactional(readOnly = true)
    public List<InvoiceLineDetail> getInvoiceDetails(
            Integer invoiceNumber) {

        if (!invoiceRepository.existsById(invoiceNumber)) {
            throw new IllegalArgumentException(
                    "Invoice not found: " + invoiceNumber);
        }

        return lineItemRepository
                .findByInvoiceNumber(invoiceNumber)
                .stream()
                .map(line -> {

                    if (line.getItemNumber() == null
                            || line.getQuantity() == null
                            || line.getQuantity() <= 0) {

                        throw new IllegalStateException(
                                "Invalid line item: " + line.getLineItemId());
                    }

                    Item item = itemRepository.findById(
                            line.getItemNumber()
                    ).orElseThrow(() ->
                            new IllegalStateException(
                                    "Referenced item not found: "
                                            + line.getItemNumber()));

                    if (item.getRetail() == null
                            || !Float.isFinite(item.getRetail())) {
                        throw new IllegalStateException(
                                "Invalid retail price for item: "
                                        + item.getItemNumber());
                    }

                    BigDecimal retail = BigDecimal.valueOf(
                            item.getRetail().doubleValue());

                    BigDecimal gross = retail.multiply(
                            BigDecimal.valueOf(line.getQuantity()));

                    return new InvoiceLineDetail(
                            line.getLineItemId(),
                            item.getItemNumber(),
                            item.getDescription(),
                            line.getQuantity(),
                            retail,
                            line.getDiscount(),
                            gross
                    );
                })
                .toList();
    }
    /**
     * Calculate the gross total for a specific invoice.
     *
     * @param invoiceNumber The unique identifier of the invoice.
     * @return The gross total as a BigDecimal.
     * @throws IllegalArgumentException if the invoice does not exist.
     */
    @Transactional(readOnly = true)
    public BigDecimal getInvoiceGrossTotal(
            Integer invoiceNumber) {

        return getInvoiceDetails(invoiceNumber)
                .stream()
                .map(InvoiceLineDetail::grossAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    /**
     * Check if a company exists in the database based on its customer number.
     *
     * @param customerNumber The customer number of the company.
     * @return true if the company exists, false otherwise.
     */
    private boolean companyExists(Long customerNumber) {

        Long count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM company WHERE customer_number = ?",
                Long.class,
                customerNumber
        );

        return count != null && count > 0;
    }
   /**
     * Check if a representative belongs to a specific company.
     *
     * @param representativeId The ID of the representative.
     * @param customerNumber   The customer number of the company.
     * @return true if the representative belongs to the company, false otherwise.
     */
    private boolean representativeBelongsToCompany(
            Long representativeId, Long customerNumber) {

        Long count = jdbcTemplate.queryForObject(
                """
                SELECT COUNT(*)
                FROM representative
                WHERE representative_id = ?
                  AND customer_number = ?
                """,
                Long.class,
                representativeId,
                customerNumber
        );

        return count != null && count > 0;
    }
   /**
     * Validate that a price is a non-negative finite number.
     *
     * @param price The price to validate.
     * @param name  The name of the price field for error messages.
     * @throws IllegalArgumentException if the price is invalid.
     */
    private void validatePrice(Float price, String name) {

        if (price == null
                || !Float.isFinite(price)
                || price < 0) {

            throw new IllegalArgumentException(
                    name + " must be a valid non-negative number");
        }
    }
}