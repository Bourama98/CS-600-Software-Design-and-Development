/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * InvoiceTest.java for providing unit tests for the Invoice class.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.domain.invoice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class InvoiceTest {


    /**
     * Test that the setLineItems method copies the input array, so that
     * changes to the input array after calling setLineItems do not affect
     * the internal state of the Invoice object.
     */
    @Test
    void T01_setLineItemsCopiesInputArray() {
        // Given
        Invoice invoice = new Invoice();
        Integer[] lineItems = {1, 2};

        // When
        invoice.setLineItems(lineItems);
        lineItems[0] = 99;

        // Then
        assertArrayEquals(new Integer[]{1, 2}, invoice.getLineItems());
    }
    /**
     * Test that the getLineItems method returns a copy of the internal array,
     * so that changes to the returned array do not affect the internal state
     * of the Invoice object.
     */
    @Test
    void T02_getLineItemsReturnsDefensiveCopy() {
        // Given
        Invoice invoice = new Invoice();
        invoice.setLineItems(new Integer[]{1, 2});

        // When
        Integer[] returned = invoice.getLineItems();
        returned[0] = 99;

        // Then
        Integer[] next = invoice.getLineItems();
        assertArrayEquals(new Integer[]{1, 2}, next);
        assertNotSame(returned, next);
    }
   /**
     * Test that setting line items to null replaces the existing values
     * with an empty array.
     */
    @Test
    void T03_setLineItemsWithNullReplacesExistingValuesWithEmptyArray() {
        // Given
        Invoice invoice = new Invoice();
        invoice.setLineItems(new Integer[]{1, 2});

        // When
        invoice.setLineItems(null);

        // Then
        assertArrayEquals(new Integer[0], invoice.getLineItems());
    }
}
