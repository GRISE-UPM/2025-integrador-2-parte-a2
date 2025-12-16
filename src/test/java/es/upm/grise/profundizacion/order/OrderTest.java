
package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderTest {

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
    }

    @Test
    void addItem_ShouldAddValidItem() {
        Item item = mock(Item.class);
        Product product = mock(Product.class);
        when(item.getPrice()).thenReturn(10.0);
        when(item.getQuantity()).thenReturn(2);
        when(item.getProduct()).thenReturn(product);

        order.addItem(item);

        assertEquals(1, order.getItems().size());
        assertTrue(order.getItems().contains(item));
    }

    @Test
    void addItem_ShouldThrowException_WhenItemIsNull() {
        assertThrows(IncorrectItemException.class, () -> order.addItem(null));
    }

    @Test
    void addItem_ShouldThrowException_WhenPriceIsNegative() {
        Item item = mock(Item.class);
        Product product = mock(Product.class);
        when(item.getPrice()).thenReturn(-5.0);
        when(item.getQuantity()).thenReturn(1);
        when(item.getProduct()).thenReturn(product);

        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    void addItem_ShouldThrowException_WhenQuantityIsZero() {
        Item item = mock(Item.class);
        Product product = mock(Product.class);
        when(item.getPrice()).thenReturn(10.0);
        when(item.getQuantity()).thenReturn(0);
        when(item.getProduct()).thenReturn(product);

        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    void addItem_ShouldAccumulateQuantity_WhenSameProductAndPrice() {
        Item item1 = mock(Item.class);
        Item item2 = mock(Item.class);
        Product product = mock(Product.class);

        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(2);
        when(item1.getProduct()).thenReturn(product);

        when(item2.getPrice()).thenReturn(10.0);
        when(item2.getQuantity()).thenReturn(3);
        when(item2.getProduct()).thenReturn(product);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(1, order.getItems().size());
        verify(item1).setQuantity(5);
    }

    @Test
    void addItem_ShouldAddNewItem_WhenSameProductDifferentPrice() {
        Item item1 = mock(Item.class);
        Item item2 = mock(Item.class);
        Product product = mock(Product.class);

        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(2);
        when(item1.getProduct()).thenReturn(product);

        when(item2.getPrice()).thenReturn(15.0);
        when(item2.getQuantity()).thenReturn(1);
        when(item2.getProduct()).thenReturn(product);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(2, order.getItems().size());
        assertTrue(order.getItems().contains(item1));
        assertTrue(order.getItems().contains(item2));
    }
}
