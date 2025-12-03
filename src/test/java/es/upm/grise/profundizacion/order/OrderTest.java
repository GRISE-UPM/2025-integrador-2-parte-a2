package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderTest {

    private Order order;
    private Product productMock;
    private Item itemMock;

    @BeforeEach
    void setUp() {
        order = new Order();
        productMock = mock(Product.class);
        itemMock = mock(Item.class);
    }

    @Test
    void constructor_createsEmptyItemList() {
        Collection<Item> items = order.getItems();
        assertNotNull(items, "La lista no debe ser nula");
        assertTrue(items.isEmpty(), "La lista debe estar vacía al inicio");
    }

    @Test
    void addItem_throwsException_whenPriceIsNegative() {
        when(itemMock.getPrice()).thenReturn(-10.0);
        when(itemMock.getQuantity()).thenReturn(1);
        when(itemMock.getProduct()).thenReturn(productMock);

        assertThrows(IncorrectItemException.class, () -> order.addItem(itemMock));
    }

    @Test
    void addItem_throwsException_whenQuantityIsZero() {
        when(itemMock.getPrice()).thenReturn(10.0);
        when(itemMock.getQuantity()).thenReturn(0);
        when(itemMock.getProduct()).thenReturn(productMock);

        assertThrows(IncorrectItemException.class, () -> order.addItem(itemMock));
    }

    @Test
    void addItem_addsNewItem_whenProductDoesNotExist() throws IncorrectItemException {
        when(itemMock.getPrice()).thenReturn(10.0);
        when(itemMock.getQuantity()).thenReturn(2);
        when(itemMock.getProduct()).thenReturn(productMock);
        when(productMock.getId()).thenReturn(1L);

        order.addItem(itemMock);

        assertEquals(1, order.getItems().size(), "Debe añadirse un nuevo item");
        assertTrue(order.getItems().contains(itemMock));
    }

    @Test
    void addItem_incrementsQuantity_whenProductExistsWithSamePrice() throws IncorrectItemException {
        // Primer item
        Item existingItem = mock(Item.class);
        when(existingItem.getPrice()).thenReturn(10.0);
        when(existingItem.getQuantity()).thenReturn(2);
        when(existingItem.getProduct()).thenReturn(productMock);
        when(productMock.getId()).thenReturn(1L);

        order.addItem(existingItem);

        // Nuevo item con mismo producto y mismo precio
        Item newItem = mock(Item.class);
        when(newItem.getPrice()).thenReturn(10.0);
        when(newItem.getQuantity()).thenReturn(3);
        when(newItem.getProduct()).thenReturn(productMock);

        order.addItem(newItem);

        // Verificar que no se añadió un nuevo item, sino que se incrementó la cantidad
        assertEquals(1, order.getItems().size(), "Debe existir solo un item");
        verify(existingItem).setQuantity(5); // 2 + 3
    }

    @Test
    void addItem_addsNewItem_whenProductExistsWithDifferentPrice() throws IncorrectItemException {
        // Primer item
        Item existingItem = mock(Item.class);
        when(existingItem.getPrice()).thenReturn(10.0);
        when(existingItem.getQuantity()).thenReturn(2);
        when(existingItem.getProduct()).thenReturn(productMock);
        when(productMock.getId()).thenReturn(1L);

        order.addItem(existingItem);

        // Nuevo item con mismo producto pero distinto precio
        Item newItem = mock(Item.class);
        when(newItem.getPrice()).thenReturn(15.0);
        when(newItem.getQuantity()).thenReturn(1);
        when(newItem.getProduct()).thenReturn(productMock);

        order.addItem(newItem);

        assertEquals(2, order.getItems().size(), "Debe añadirse un nuevo item porque el precio es distinto");
    }
}
