package es.upm.grise.profundizacion.order;

import java.util.ArrayList;
import java.util.Collection;

public class Order {

    private Collection<Item> items;

    /*
     * Constructor
     */
    
	public Order() {
		this.items = new ArrayList<>();
	}


    /*
     * Method to code / test
     */
    public void addItem(Item item) {

        // Validación de nulo (defensiva; la especificación no lo menciona explícitamente)
        if (item == null) {
            throw new IncorrectItemException("El item no puede ser nulo.");
        }

        // Validación del precio: debe ser >= 0
        if (item.getPrice() < 0) {
            throw new IncorrectItemException("El precio del item debe ser mayor o igual a cero.");
        }

        // Validación de la cantidad: debe ser > 0
        if (item.getQuantity() <= 0) {
            throw new IncorrectItemException("La cantidad del item debe ser mayor que cero.");
        }

        // Si existe ya un item del mismo producto y mismo precio, se acumula la cantidad.
        for (Item existing : this.items) {
            boolean sameProduct;
            Object p1 = existing.getProduct();
            Object p2 = item.getProduct();
            sameProduct = (p1 == null ? p2 == null : p1.equals(p2));

            boolean samePrice = Double.compare(existing.getPrice(), item.getPrice()) == 0;

            if (sameProduct && samePrice) {
                // Acumular cantidades
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                return;
            }
        }

        // Si el producto ya existe pero con precio distinto, se añade como item independiente;
        // si no existe el producto, también se añade.
        this.items.add(item);
    }
    
    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }

}


