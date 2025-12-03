
package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;

public class OrderTest {

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
    }

    @Test
    void testOrderStartsEmpty() {
        Collection<Item> items = order.getItems();
        assertNotNull(items, "La lista de items no debe ser nula");
        assertTrue(items.isEmpty(), "La lista debe estar vacía al inicio");
    }

    @Test
    void testAddValidItem() throws IncorrectItemException {
        Item item = mock(Item.class);
        Product product = mock(Product.class);

        when(item.getPrice()).thenReturn(10.0);
        when(item.getQuantity()).thenReturn(2);
        when(item.getProduct()).thenReturn(product);

        order.addItem(item);

        assertEquals(1, order.getItems().size(), "Debe haber un item en la lista");
    }

    @Test
    void testAddItemWithNegativePriceThrowsException() {
        Item item = mock(Item.class);
        Product product = mock(Product.class);

        when(item.getPrice()).thenReturn(-5.0);
        when(item.getQuantity()).thenReturn(1);
        when(item.getProduct()).thenReturn(product);

        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    void testAddItemWithZeroQuantityThrowsException() {
        Item item = mock(Item.class);
        Product product = mock(Product.class);

        when(item.getPrice()).thenReturn(10.0);
        when(item.getQuantity()).thenReturn(0);
        when(item.getProduct()).thenReturn(product);

        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    void testAddSameProductSamePriceIncrementsQuantity() throws IncorrectItemException {
        
        Item item1 = mock(Item.class);
        Item item2 = mock(Item.class);
        Product product = mock(Product.class);
            
        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(2);
        when(item1.getProduct()).thenReturn(product);
            
        when(item2.getPrice()).thenReturn(10.0);
        when(item2.getQuantity()).thenReturn(3);
        when(item2.getProduct()).thenReturn(product);
            
        // Simular comportamiento dinámico en item1
        final int[] quantityHolder = {2};
        when(item1.getQuantity()).thenAnswer(invocation -> quantityHolder[0]);
        doAnswer(invocation -> {
            quantityHolder[0] = invocation.getArgument(0);
            return null;
        }).when(item1).setQuantity(anyInt());
        
        order.addItem(item1);
        order.addItem(item2);
        
        assertEquals(5, item1.getQuantity(), "La cantidad debe ser la suma de ambas");
        
    }

    @Test
    void testAddSameProductDifferentPriceAddsNewItem() throws IncorrectItemException {
        Item item1 = mock(Item.class);
        Item item2 = mock(Item.class);
        Product product = mock(Product.class);

        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(2);
        when(item1.getProduct()).thenReturn(product);

        when(item2.getPrice()).thenReturn(15.0);
        when(item2.getQuantity()).thenReturn(3);
        when(item2.getProduct()).thenReturn(product);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(2, order.getItems().size(), "Debe haber dos items porque el precio es distinto");
    }
}
