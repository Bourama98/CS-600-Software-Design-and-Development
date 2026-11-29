/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * SalesguruApplicationTests.java for providing unit tests for the application.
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
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SalesOrderServiceTest {

    @Mock
    private ItemRepository itemRepository;
    @Mock
    private InvoiceRepository invoiceRepository;
    @Mock
    private LineItemRepository lineItemRepository;
    @Mock
    private DataSource dataSource;

    private SalesOrderService service;

    @BeforeEach
    void setUp() {
        service = new SalesOrderService(
                itemRepository, invoiceRepository, lineItemRepository, dataSource);
    }

    @AfterEach
    void doesNotUseDataSource() {
        verifyNoInteractions(dataSource);
    }
    /**
     * Test cases for the createItem method in SalesOrderService.
     * These tests cover valid and invalid inputs for creating items.
     */
    @ParameterizedTest
    @MethodSource("validItems")
    void T04_createItemSavesValidValues(String description, Float cost, Float retail) {
        // Given
        when(itemRepository.save(any(Item.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Item result = service.createItem(description, cost, retail);

        // Then
        assertEquals(description, result.getDescription());
        assertEquals(cost, result.getCost());
        assertEquals(retail, result.getRetail());
        verify(itemRepository).save(result);
        verifyNoInteractions(invoiceRepository, lineItemRepository);
    }

    private static Stream<Arguments> validItems() {
        return Stream.of(
                Arguments.of("Notebook", 6.0f, 12.5f),
                Arguments.of("x".repeat(128), 0.0f, 0.0f));
    }
    /**
     * Test cases for the createItem method in SalesOrderService.
     * These tests cover invalid descriptions for creating items.
     */
    @ParameterizedTest
    @MethodSource("invalidDescriptions")
    void T05_createItemRejectsInvalidDescriptions(String description) {
        // When / Then
        assertThrows(IllegalArgumentException.class,
                () -> service.createItem(description, 1.0f, 2.0f));
        verifyNoInteractions(itemRepository, invoiceRepository, lineItemRepository);
    }

    private static Stream<Arguments> invalidDescriptions() {
        return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of(" \t"),
                Arguments.of("x".repeat(129)));
    }
    /**
     * Test cases for the createItem method in SalesOrderService.
     * These tests cover invalid cost and retail prices for creating items.
     */
    @ParameterizedTest
    @MethodSource("invalidPrices")
    void T06_createItemRejectsInvalidCostOrRetail(Float cost, Float retail) {
        // When / Then
        assertThrows(IllegalArgumentException.class,
                () -> service.createItem("Notebook", cost, retail));
        verifyNoInteractions(itemRepository, invoiceRepository, lineItemRepository);
    }

    private static Stream<Arguments> invalidPrices() {
        return Stream.of(null, -0.01f, Float.NaN, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY)
                .flatMap(price -> Stream.of(
                        Arguments.of(price, 1.0f),
                        Arguments.of(1.0f, price)));
    }

    /**
     * Test cases for the createInvoice method in SalesOrderService.
     * These tests cover incomplete initial input for creating invoices.
     */
    @ParameterizedTest
    @MethodSource("incompleteInvoices")
    void T07_createInvoiceRejectsIncompleteInitialInput(
            Long customer, Long representative, LocalDate date,
            List<SalesOrderService.LineItemRequest> lines) {
        // When / Then
        assertThrows(IllegalArgumentException.class,
                () -> service.createInvoice(customer, representative, date, lines));
        verifyNoInteractions(itemRepository, invoiceRepository, lineItemRepository);
    }

    private static Stream<Arguments> incompleteInvoices() {
        LocalDate date = LocalDate.of(2026, 11, 22);
        List<SalesOrderService.LineItemRequest> lines =
                List.of(new SalesOrderService.LineItemRequest(1, 1, 0.0f));
        return Stream.of(
                Arguments.of(null, 2L, date, lines),
                Arguments.of(1L, null, date, lines),
                Arguments.of(1L, 2L, null, lines),
                Arguments.of(1L, 2L, date, null),
                Arguments.of(1L, 2L, date, List.of()));
    }

    /**
     * Test cases for the getInvoiceDetails method in SalesOrderService.
     * These tests cover calculating gross amounts and preserving stored discounts.
     */
    @Test
    void T08_getInvoiceDetailsCalculatesGrossAndPreservesStoredDiscount() {
        // Given
        LineItem line = line(101, 7, 3, 15.0f);
        Item item = item(7, "Notebook", 12.5f);
        when(invoiceRepository.existsById(42)).thenReturn(true);
        when(lineItemRepository.findByInvoiceNumber(42)).thenReturn(List.of(line));
        when(itemRepository.findById(7)).thenReturn(Optional.of(item));

        // When
        List<SalesOrderService.InvoiceLineDetail> details = service.getInvoiceDetails(42);

        // Then
        assertEquals(1, details.size());
        SalesOrderService.InvoiceLineDetail detail = details.getFirst();
        assertEquals(101, detail.lineItemId());
        assertEquals(7, detail.itemNumber());
        assertEquals("Notebook", detail.description());
        assertEquals(3, detail.quantity());
        assertEquals(0, new BigDecimal("12.5").compareTo(detail.retailPrice()));
        assertEquals(15.0f, detail.discount());
        assertEquals(0, new BigDecimal("37.5").compareTo(detail.grossAmount()));
    }

    /**
     * Test cases for the getInvoiceGrossTotal method in SalesOrderService.
     * These tests cover summing multiple undiscounted line items.
     */
    @Test
    void T09_getInvoiceGrossTotalSumsMultipleUndiscountedLines() {
        // Given
        when(invoiceRepository.existsById(42)).thenReturn(true);
        when(lineItemRepository.findByInvoiceNumber(42)).thenReturn(List.of(
                line(101, 7, 3, 15.0f), line(102, 8, 2, null)));
        when(itemRepository.findById(7)).thenReturn(Optional.of(item(7, "Notebook", 12.5f)));
        when(itemRepository.findById(8)).thenReturn(Optional.of(item(8, "Folder", 8.0f)));

        // When
        BigDecimal total = service.getInvoiceGrossTotal(42);

        // Then
        assertEquals(0, new BigDecimal("53.5").compareTo(total));
    }
   /**
     * Test cases for the getInvoiceGrossTotal method in SalesOrderService.
     * These tests cover invoices without line items.
     */
    @Test
    void T10_getInvoiceGrossTotalReturnsZeroForInvoiceWithoutLines() {
        // Given
        when(invoiceRepository.existsById(42)).thenReturn(true);
        when(lineItemRepository.findByInvoiceNumber(42)).thenReturn(List.of());

        // When
        BigDecimal total = service.getInvoiceGrossTotal(42);

        // Then
        assertEquals(BigDecimal.ZERO, total);
        verifyNoInteractions(itemRepository);
    }
   /**
     * Test cases for the getInvoiceDetails method in SalesOrderService.
     * These tests cover missing invoices, missing item numbers, invalid quantities,
     * and missing referenced items.
     */
    @Test
    void T11_getInvoiceDetailsRejectsMissingInvoice() {
        // Given
        when(invoiceRepository.existsById(42)).thenReturn(false);

        // When / Then
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> service.getInvoiceDetails(42));
        assertEquals("Invoice not found: 42", exception.getMessage());
        verifyNoInteractions(lineItemRepository, itemRepository);
    }
   /**
     * Test cases for the getInvoiceDetails method in SalesOrderService.
     * These tests cover missing invoices, missing item numbers, invalid quantities,
     * and missing referenced items.
     */
    @ParameterizedTest
    @MethodSource("invalidLines")
    void T12_getInvoiceDetailsRejectsMissingItemNumberOrInvalidQuantity(
            Integer itemNumber, Integer quantity) {
        // Given
        when(invoiceRepository.existsById(42)).thenReturn(true);
        when(lineItemRepository.findByInvoiceNumber(42))
                .thenReturn(List.of(line(101, itemNumber, quantity, null)));

        // When / Then
        IllegalStateException exception = assertThrows(
                IllegalStateException.class, () -> service.getInvoiceDetails(42));
        assertEquals("Invalid line item: 101", exception.getMessage());
        verifyNoInteractions(itemRepository);
    }

    private static Stream<Arguments> invalidLines() {
        return Stream.of(
                Arguments.of(null, 1),
                Arguments.of(7, null),
                Arguments.of(7, 0),
                Arguments.of(7, -1));
    }
   /**
     * Test cases for the getInvoiceDetails method in SalesOrderService.
     * These tests cover missing invoices, missing item numbers, invalid quantities,
     * and missing referenced items.
     */
    @Test
    void T13_getInvoiceDetailsRejectsMissingReferencedItem() {
        // Given
        when(invoiceRepository.existsById(42)).thenReturn(true);
        when(lineItemRepository.findByInvoiceNumber(42)).thenReturn(List.of(line(101, 7, 1, null)));
        when(itemRepository.findById(7)).thenReturn(Optional.empty());

        // When / Then
        IllegalStateException exception = assertThrows(
                IllegalStateException.class, () -> service.getInvoiceDetails(42));
        assertEquals("Referenced item not found: 7", exception.getMessage());
    }
   /**
     * Test cases for the getInvoiceDetails method in SalesOrderService.
     * These tests cover invalid persisted retail prices for line items.
     */
    @ParameterizedTest
    @MethodSource("invalidRetailPrices")
    void T14_getInvoiceDetailsRejectsInvalidPersistedRetailPrice(Float retail) {
        // Given
        when(invoiceRepository.existsById(42)).thenReturn(true);
        when(lineItemRepository.findByInvoiceNumber(42)).thenReturn(List.of(line(101, 7, 1, null)));
        when(itemRepository.findById(7)).thenReturn(Optional.of(item(7, "Notebook", retail)));

        // When / Then
        IllegalStateException exception = assertThrows(
                IllegalStateException.class, () -> service.getInvoiceDetails(42));
        assertEquals("Invalid retail price for item: 7", exception.getMessage());
    }
   /**
     * Test cases for the getInvoicesForCompany method in SalesOrderService.
     * These tests cover retrieving invoices for a specific company.
     */
    @Test
    void T20_getInvoicesForCompanyReturnsRepositoryResults() {
        // Given
        Invoice first = new Invoice();
        Invoice second = new Invoice();
        first.setInvoiceNumber(42);
        first.setCustomerNumber(12L);
        second.setInvoiceNumber(43);
        second.setCustomerNumber(12L);
        List<Invoice> invoices = List.of(first, second);
        when(invoiceRepository.findByCustomerNumber(12L)).thenReturn(invoices);

        // When
        List<Invoice> result = service.getInvoicesForCompany(12L);

        // Then
        assertEquals(invoices, result);
        verify(invoiceRepository).findByCustomerNumber(12L);
        verifyNoInteractions(itemRepository, lineItemRepository);
    }
   /**
     * Test cases for the getAllItems method in SalesOrderService.
     * These tests cover propagating repository failures.
     */
    @Test
    void T23_getAllItemsPropagatesRepositoryFailure() {
        // Given
        RuntimeException failure = new IllegalStateException("Repository failure");
        when(itemRepository.findAll()).thenThrow(failure);

        // When / Then
        RuntimeException actual = assertThrows(RuntimeException.class, () -> service.getAllItems());
        assertSame(failure, actual);
        verify(itemRepository).findAll();
        verifyNoInteractions(invoiceRepository, lineItemRepository);
    }

    private static Stream<Arguments> invalidRetailPrices() {
        return Stream.of(
                Arguments.of((Float) null),
                Arguments.of(Float.NaN),
                Arguments.of(Float.POSITIVE_INFINITY),
                Arguments.of(Float.NEGATIVE_INFINITY));
    }

    private static LineItem line(Integer id, Integer itemNumber, Integer quantity, Float discount) {
        LineItem line = new LineItem();
        line.setLineItemId(id);
        line.setItemNumber(itemNumber);
        line.setQuantity(quantity);
        line.setDiscount(discount);
        return line;
    }

    private static Item item(Integer id, String description, Float retail) {
        Item item = new Item();
        item.setItemNumber(id);
        item.setDescription(description);
        item.setRetail(retail);
        return item;
    }
}
