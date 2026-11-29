/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * InvoiceDetailsServiceTest.java for testing the InvoiceDetailsService class.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.application;

import com.snhu.mscs.cs600.salesguru.domain.invoice.LineItem;
import com.snhu.mscs.cs600.salesguru.domain.item.Item;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.ItemRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.LineItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InvoiceDetailsServiceTest {

    @Mock
    private LineItemRepository lineItemRepository;
    @Mock
    private ItemRepository itemRepository;

    /**
     * Test case for the getInvoiceLines method in InvoiceDetailsService.
     * This test covers retrieving and mapping line items for a specific invoice.
     */
    @Test
    void T21_getInvoiceLinesRetrievesAndMapsLinesForInvoice() {
        // Given
        InvoiceDetailsService service = new InvoiceDetailsService(lineItemRepository, itemRepository);
        LineItem line = new LineItem();
        line.setItemNumber(7);
        line.setQuantity(3);
        line.setDiscount(10.0f);
        Item item = new Item();
        item.setItemNumber(7);
        item.setDescription("Notebook");
        item.setRetail(12.5f);
        when(lineItemRepository.findByInvoiceNumber(42)).thenReturn(List.of(line));
        when(itemRepository.findById(7)).thenReturn(Optional.of(item));

        // When
        List<InvoiceDetailsService.InvoiceLineDetail> lines = service.getInvoiceLines(42);

        // Then
        assertEquals(1, lines.size());
        assertEquals(7, lines.getFirst().itemNumber());
        assertEquals("Notebook", lines.getFirst().description());
        assertEquals(3, lines.getFirst().quantity());
        assertEquals(12.5f, lines.getFirst().retailPrice());
        assertEquals(10.0f, lines.getFirst().discount());
        assertEquals(0, new BigDecimal("37.5").compareTo(lines.getFirst().grossAmount()));
        verify(lineItemRepository).findByInvoiceNumber(42);
        verify(itemRepository).findById(7);
    }
}
