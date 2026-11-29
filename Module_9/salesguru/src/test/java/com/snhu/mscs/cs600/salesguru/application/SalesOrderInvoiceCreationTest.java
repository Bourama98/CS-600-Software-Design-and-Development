/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * SalesOrderInvoiceCreationTest.java for testing the SalesOrderService class.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.application;

import com.snhu.mscs.cs600.salesguru.domain.invoice.Invoice;
import com.snhu.mscs.cs600.salesguru.domain.invoice.LineItem;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.InvoiceRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.ItemRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.LineItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SalesOrderInvoiceCreationTest {

    private static final LocalDate DATE = LocalDate.of(2026, 11, 22);

    @Mock
    private ItemRepository itemRepository;
    @Mock
    private InvoiceRepository invoiceRepository;
    @Mock
    private LineItemRepository lineItemRepository;
    @Mock
    private DataSource dataSource;
    @Mock
    private Connection connection;

    private SalesOrderService service;

    @BeforeEach
    void setUp() {
        service = new SalesOrderService(
                itemRepository, invoiceRepository, lineItemRepository, dataSource);
    }
   /**
     * Test cases for the createInvoice method in SalesOrderService.
     * These tests cover successful invoice creation, validation of company and representative,
     * and validation of line items.
     */
    @Test
    void T15_createInvoiceReturnsInvoiceWithSavedLineIds() throws SQLException {
        // Given
        LookupStatements lookups = stubLookups(1, 1);
        when(itemRepository.existsById(7)).thenReturn(true);
        stubGeneratedIds();

        // When
        Invoice invoice = service.createInvoice(12L, 34L, DATE,
                List.of(new SalesOrderService.LineItemRequest(7, 3, 10.0f)));

        // Then
        assertEquals(42, invoice.getInvoiceNumber());
        assertArrayEquals(new Integer[]{101}, invoice.getLineItems());
        verify(lookups.company()).setObject(1, 12L);
        verify(lookups.representative()).setObject(1, 34L);
        verify(lookups.representative()).setObject(2, 12L);
        verify(itemRepository).existsById(7);
        verify(invoiceRepository, times(2)).saveAndFlush(invoice);
        verify(lineItemRepository).save(any(LineItem.class));
    }
   /**
     * Test cases for the createInvoice method in SalesOrderService.
     * These tests cover successful invoice creation, validation of company and representative,
     * and validation of line items.
     */
    @Test
    void T16_createInvoiceSavesExpectedInvoiceAndLineValues() throws SQLException {
        // Given
        stubLookups(1, 1);
        when(itemRepository.existsById(7)).thenReturn(true);
        when(itemRepository.existsById(8)).thenReturn(true);
        stubGeneratedIds();

        // When
        Invoice invoice = service.createInvoice(12L, 34L, DATE, List.of(
                new SalesOrderService.LineItemRequest(7, 3, 10.0f),
                new SalesOrderService.LineItemRequest(8, 2, null)));

        // Then
        ArgumentCaptor<Invoice> invoiceCaptor = ArgumentCaptor.forClass(Invoice.class);
        ArgumentCaptor<LineItem> lineCaptor = ArgumentCaptor.forClass(LineItem.class);
        verify(invoiceRepository, times(2)).saveAndFlush(invoiceCaptor.capture());
        verify(lineItemRepository, times(2)).save(lineCaptor.capture());
        assertSame(invoice, invoiceCaptor.getAllValues().getFirst());
        assertSame(invoice, invoiceCaptor.getAllValues().getLast());
        assertEquals(12L, invoice.getCustomerNumber());
        assertEquals(34L, invoice.getRepresentativeId());
        assertEquals(DATE, invoice.getDateOfSale());
        assertArrayEquals(new Integer[]{101, 102}, invoice.getLineItems());

        List<LineItem> lines = lineCaptor.getAllValues();
        assertEquals(42, lines.get(0).getInvoiceNumber());
        assertEquals(7, lines.get(0).getItemNumber());
        assertEquals(3, lines.get(0).getQuantity());
        assertEquals(10.0f, lines.get(0).getDiscount());
        assertEquals(42, lines.get(1).getInvoiceNumber());
        assertEquals(8, lines.get(1).getItemNumber());
        assertEquals(2, lines.get(1).getQuantity());
        assertNull(lines.get(1).getDiscount());
    }
   /**
     * Test cases for the createInvoice method in SalesOrderService.
     * These tests cover successful invoice creation, validation of company and representative,
     * and validation of line items.
     */
    @Test
    void T17_createInvoiceRejectsNonexistentCompany() throws SQLException {
        // Given
        stubLookups(0, null);

        // When / Then
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> service.createInvoice(12L, 34L, DATE, validLine()));
        assertEquals("Company does not exist: 12", error.getMessage());
        verifyNoInteractions(itemRepository, invoiceRepository, lineItemRepository);
    }
    /**
      * Test cases for the createInvoice method in SalesOrderService.
      * These tests cover successful invoice creation, validation of company and representative,
      * and validation of line items.
      */
    @Test
    void T18_createInvoiceRejectsRepresentativeFromAnotherCompany() throws SQLException {
        // Given
        stubLookups(1, 0);

        // When / Then
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> service.createInvoice(12L, 34L, DATE, validLine()));
        assertEquals("Representative does not belong to the company", error.getMessage());
        verifyNoInteractions(itemRepository, invoiceRepository, lineItemRepository);
    }
  /**
    * Test cases for the createInvoice method in SalesOrderService.
    * These tests cover successful invoice creation, validation of company and representative,
    * and validation of line items.
    */
    @ParameterizedTest
    @MethodSource("invalidLines")
    void T19_createInvoiceRejectsInvalidLineItems(
            SalesOrderService.LineItemRequest line, String expectedMessage) throws SQLException {
        // Given
        stubLookups(1, 1);

        // When / Then
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> service.createInvoice(12L, 34L, DATE, Collections.singletonList(line)));
        assertEquals(expectedMessage, error.getMessage());
        verifyNoInteractions(invoiceRepository, lineItemRepository);
    }
    /**
      * The methods below provide test data for the parameterized tests above, specifically for invalid line items.
      * Each argument consists of a LineItemRequest and the expected error message when that line item is processed.
      * The invalid line items include cases with null values, zero or negative quantities,
      * and invalid discount values (NaN or infinite).
      * The expected error messages are used to verify that the service correctly identifies and reports the issues
      * with the provided line items.
      * These methods are used in conjunction with the @ParameterizedTest annotation to run the same test
      * logic with different inputs, ensuring comprehensive coverage of potential edge cases in line item validation.
      * The use of Stream.of and Arguments.of allows for a clean and readable way to define multiple test cases in a single method,
      * making it easier to maintain and extend the test suite as needed.
      */
    private static Stream<Arguments> invalidLines() {
        String invalidLine = "Each line requires an item and positive quantity";
        String invalidDiscount = "Discount must be a finite number";
        return Stream.of(
                Arguments.of(null, invalidLine),
                Arguments.of(new SalesOrderService.LineItemRequest(null, 1, null), invalidLine),
                Arguments.of(new SalesOrderService.LineItemRequest(7, null, null), invalidLine),
                Arguments.of(new SalesOrderService.LineItemRequest(7, 0, null), invalidLine),
                Arguments.of(new SalesOrderService.LineItemRequest(7, -1, null), invalidLine),
                Arguments.of(new SalesOrderService.LineItemRequest(7, 1, Float.NaN), invalidDiscount),
                Arguments.of(new SalesOrderService.LineItemRequest(7, 1, Float.POSITIVE_INFINITY), invalidDiscount),
                Arguments.of(new SalesOrderService.LineItemRequest(7, 1, Float.NEGATIVE_INFINITY), invalidDiscount),
                Arguments.of(new SalesOrderService.LineItemRequest(999, 1, null), "Item does not exist: 999"));
    }

    private LookupStatements stubLookups(long companyCount, Integer representativeCount) throws SQLException {
        when(dataSource.getConnection()).thenReturn(connection);
        PreparedStatement company = stubCountQuery("FROM company", companyCount);
        PreparedStatement representative = null;
        if (representativeCount != null) {
            representative = stubCountQuery("FROM representative", representativeCount);
        }
        return new LookupStatements(company, representative);
    }

    private PreparedStatement stubCountQuery(String sqlFragment, long count) throws SQLException {
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        ResultSetMetaData metadata = mock(ResultSetMetaData.class);
        when(connection.prepareStatement(contains(sqlFragment))).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, false);
        when(result.getMetaData()).thenReturn(metadata);
        when(metadata.getColumnCount()).thenReturn(1);
        when(result.getLong(1)).thenReturn(count);
        return statement;
    }

    private record LookupStatements(PreparedStatement company, PreparedStatement representative) {}

    private void stubGeneratedIds() {
        when(invoiceRepository.saveAndFlush(any(Invoice.class))).thenAnswer(invocation -> {
            Invoice invoice = invocation.getArgument(0);
            if (invoice.getInvoiceNumber() == null) {
                assertArrayEquals(new Integer[0], invoice.getLineItems());
                invoice.setInvoiceNumber(42);
            }
            return invoice;
        });
        AtomicInteger nextId = new AtomicInteger(101);
        when(lineItemRepository.save(any(LineItem.class))).thenAnswer(invocation -> {
            LineItem line = invocation.getArgument(0);
            line.setLineItemId(nextId.getAndIncrement());
            return line;
        });
    }

    private static List<SalesOrderService.LineItemRequest> validLine() {
        return List.of(new SalesOrderService.LineItemRequest(7, 1, 0.0f));
    }
}
