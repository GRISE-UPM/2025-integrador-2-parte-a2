package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collection;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;

public class OrderTest {

    @Test
    public void testOrderIsEmpty() {
        Order order = new Order();
        assertEquals(0, order.getItems().size());
    }

    @Test
    public void testAddItemNull() {
        Order order = new Order();
        assertThrows(IncorrectItemException.class, () -> order.addItem(null));
    }

    @Test
    public void testAddItemNegativePrice() {
        Order order = new Order();
        Item item = Mockito.mock(Item.class);
        Mockito.when(item.getPrice()).thenReturn(-10.0);
        Mockito.when(item.getQuantity()).thenReturn(1);
        Product product = Mockito.mock(Product.class);
        Mockito.when(product.getId()).thenReturn(1L);
        Mockito.when(item.getProduct()).thenReturn(product);

        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    public void testAddItemZeroQuantity() {
        Order order = new Order();
        Item item = Mockito.mock(Item.class);
        Mockito.when(item.getPrice()).thenReturn(10.0);
        Mockito.when(item.getQuantity()).thenReturn(0);
        Product product = Mockito.mock(Product.class);
        Mockito.when(product.getId()).thenReturn(1L);
        Mockito.when(item.getProduct()).thenReturn(product);

        assertThrows(IncorrectItemException.class, () -> order.addItem(item));
    }

    @Test
    public void testAddItemNewProduct() throws IncorrectItemException {
        Order order = new Order();
        Item item = Mockito.mock(Item.class);
        Mockito.when(item.getPrice()).thenReturn(10.0);
        Mockito.when(item.getQuantity()).thenReturn(2);
        Product product = Mockito.mock(Product.class);
        Mockito.when(product.getId()).thenReturn(1L);
        Mockito.when(item.getProduct()).thenReturn(product);

        order.addItem(item);
        assertEquals(1, order.getItems().size());
    }

    @Test
    public void testAddItemExistingProductSamePrice() throws IncorrectItemException {
        Order order = new Order();

        Item existingItem = Mockito.mock(Item.class);
        Product product = Mockito.mock(Product.class);
        Mockito.when(product.getId()).thenReturn(1L);
        Mockito.when(existingItem.getProduct()).thenReturn(product);
        Mockito.when(existingItem.getPrice()).thenReturn(10.0);
        Mockito.when(existingItem.getQuantity()).thenReturn(2);

        order.addItem(existingItem);

        Item newItem = Mockito.mock(Item.class);
        Mockito.when(newItem.getProduct()).thenReturn(product);
        Mockito.when(newItem.getPrice()).thenReturn(10.0);
        Mockito.when(newItem.getQuantity()).thenReturn(3);

        order.addItem(newItem);

        assertEquals(1, order.getItems().size());
        Mockito.verify(existingItem).setQuantity(Mockito.eq(5));
    }

    @Test
    public void testAddItemExistingProductDifferentPrice() throws IncorrectItemException {
        Order order = new Order();

        Item existingItem = Mockito.mock(Item.class);
        Product product = Mockito.mock(Product.class);
        Mockito.when(product.getId()).thenReturn(1L);
        Mockito.when(existingItem.getProduct()).thenReturn(product);
        Mockito.when(existingItem.getPrice()).thenReturn(10.0);
        Mockito.when(existingItem.getQuantity()).thenReturn(2);

        order.addItem(existingItem);

        Item newItem = Mockito.mock(Item.class);
        Mockito.when(newItem.getProduct()).thenReturn(product);
        Mockito.when(newItem.getPrice()).thenReturn(20.0);
        Mockito.when(newItem.getQuantity()).thenReturn(1);

        order.addItem(newItem);

        assertEquals(2, order.getItems().size());
    }
}

