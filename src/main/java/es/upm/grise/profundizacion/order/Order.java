package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;


/**
 * Clase Order: representa un pedido que contiene una lista de items.
 * Cada item corresponde a un producto seleccionado por el cliente.
 */
public class Order {

    // Lista de items en la orden (inicialmente vacía pero no nula)
    private Collection<Item> items;

    /**
     * Constructor: inicializa la lista de items como vacía.
     */
    public Order() {
        this.items = new ArrayList<>();
    }

    /**
     * Método para añadir un item a la orden.
     * Reglas:
     * 1. El precio del item debe ser >= 0, si no se lanza IncorrectItemException.
     * 2. La cantidad del item debe ser > 0, si no se lanza IncorrectItemException.
     * 3. Si el producto ya existe en la lista:
     *    - Si el precio es igual, se incrementa la cantidad.
     *    - Si el precio es distinto, se añade como un nuevo item.
     * 4. Si el producto no existe, se añade el nuevo item.
     *
     * @param item El item a añadir.
     * @throws IncorrectItemException si el precio o la cantidad son inválidos.
     */
    public void addItem(Item item) throws IncorrectItemException {
        // Validaciones
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("El precio no puede ser negativo.");
        }
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("La cantidad debe ser mayor que cero.");
        }

        // Buscar si el producto ya existe en la lista
        for (Item existingItem : items) {
            if (existingItem.getProduct().equals(item.getProduct())) {
                // Producto encontrado
                if (existingItem.getPrice() == item.getPrice()) {
                    // Mismo precio → incrementar cantidad
                    existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                    return; // No añadimos un nuevo item
                }
                // Precio distinto → se añade como nuevo item
            }
        }

        // Si no existe o el precio es distinto, añadir el item
        items.add(item);
    }

    /**
     * Getter para obtener la lista de items.
     *
     * @return Colección de items en la orden.
     */
    public Collection<Item> getItems() {
        return this.items;
    }
}

