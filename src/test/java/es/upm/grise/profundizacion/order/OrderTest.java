package es.upm.grise.profundizacion.order;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderTest {

    private Order order;

    @BeforeEach
    public void setUp() {
        order = new Order();
    }

    // --- Constructor ---

    @Test
    public void constructorInicializaItemsComoColeccionVaciaNoNula() {
        Collection<Item> items = order.getItems();
        assertNotNull(items, "La colección de items no debe ser null");
        assertTrue(items.isEmpty(), "La colección de items debe empezar vacía");
    }

    // --- Casos de error / validación ---

    @Test
    public void addItem_conItemNull_lanzaIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> order.addItem(null),
                "Se esperaba IllegalArgumentException al pasar item null");
    }

    @Test
    public void addItem_conPrecioNegativo_lanzaIncorrectItemException_yNoModificaColeccion() {

        Item item = mock(Item.class);
        when(item.getPrice()).thenReturn(-1.0);
        when(item.getQuantity()).thenReturn(1);

        int sizeAntes = order.getItems().size();

        assertThrows(IncorrectItemException.class,
                () -> order.addItem(item),
                "Se esperaba IncorrectItemException para precio negativo");

        assertEquals(sizeAntes, order.getItems().size(),
                "La colección no debe modificarse si el item es incorrecto");
    }

    @Test
    public void addItem_conCantidadNoPositiva_lanzaIncorrectItemException_yNoModificaColeccion() {

        Item item = mock(Item.class);
        when(item.getPrice()).thenReturn(10.0);
        when(item.getQuantity()).thenReturn(0); // o negativo

        int sizeAntes = order.getItems().size();

        assertThrows(IncorrectItemException.class,
                () -> order.addItem(item),
                "Se esperaba IncorrectItemException para cantidad <= 0");

        assertEquals(sizeAntes, order.getItems().size(),
                "La colección no debe modificarse si el item es incorrecto");
    }

    // --- Casos correctos ---

    @Test
    public void addItem_itemValido_seAnadeALaColeccion() throws IncorrectItemException {
        Product product = mock(Product.class);
        Item item = mock(Item.class);

        when(item.getProduct()).thenReturn(product);
        when(item.getPrice()).thenReturn(10.0);
        when(item.getQuantity()).thenReturn(2);

        order.addItem(item);

        assertEquals(1, order.getItems().size(),
                "Debe haber un item en la colección");
        assertTrue(order.getItems().contains(item),
                "La colección debe contener el item añadido");
    }

    @Test
    public void addItem_mismoProductoYPrecio_incrementaCantidadSinAnadirNuevoItem()
            throws IncorrectItemException {

        Product product = mock(Product.class);

        // Primer item
        Item item1 = mock(Item.class);
        when(item1.getProduct()).thenReturn(product);
        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(2);

        // Segundo item: mismo product y mismo price
        Item item2 = mock(Item.class);
        when(item2.getProduct()).thenReturn(product);
        when(item2.getPrice()).thenReturn(10.0);
        when(item2.getQuantity()).thenReturn(3);

        order.addItem(item1);
        assertEquals(1, order.getItems().size());

        order.addItem(item2);

        // Debe seguir habiendo solo un item
        assertEquals(1, order.getItems().size(),
                "No se debe añadir un nuevo item si product y price son iguales");

        // Se debe haber llamado a setQuantity en el item existente (item1)
        verify(item1).setQuantity(2 + 3);

        // El segundo mock NO debería recibir setQuantity
        verify(item2, never()).setQuantity(anyInt());
    }

    @Test
    public void addItem_mismoProductoPrecioDistinto_anadeNuevoItem()
            throws IncorrectItemException {

        Product product = mock(Product.class);

        // Item 1: product P, price 10
        Item item1 = mock(Item.class);
        when(item1.getProduct()).thenReturn(product);
        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(2);

        // Item 2: mismo product P, price 20
        Item item2 = mock(Item.class);
        when(item2.getProduct()).thenReturn(product);
        when(item2.getPrice()).thenReturn(20.0);
        when(item2.getQuantity()).thenReturn(1);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(2, order.getItems().size(),
                "Deben existir dos items al tener mismo producto pero distinto precio");
        assertTrue(order.getItems().contains(item1));
        assertTrue(order.getItems().contains(item2));

        // No se debe haber combinado cantidades en item1
        verify(item1, never()).setQuantity(anyInt());
    }

    @Test
    public void addItem_distintoProductoMismoPrecio_anadeNuevoItem()
            throws IncorrectItemException {

        Product product1 = mock(Product.class);
        Product product2 = mock(Product.class); // Distinto objeto → distinto producto

        Item item1 = mock(Item.class);
        when(item1.getProduct()).thenReturn(product1);
        when(item1.getPrice()).thenReturn(10.0);
        when(item1.getQuantity()).thenReturn(2);

        Item item2 = mock(Item.class);
        when(item2.getProduct()).thenReturn(product2);
        when(item2.getPrice()).thenReturn(10.0); // mismo precio, pero otro producto
        when(item2.getQuantity()).thenReturn(5);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(2, order.getItems().size(),
                "Deben existir dos items al tener distinto producto");
        assertTrue(order.getItems().contains(item1));
        assertTrue(order.getItems().contains(item2));
    }

}

