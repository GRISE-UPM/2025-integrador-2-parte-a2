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
    public void addItem(Item item) throws IncorrectItemException {

        if(item == null) {
            throw new IllegalArgumentException("Item no puede ser null");
        }

        if(item.getPrice() < 0) {
            throw new IncorrectItemException("El precio no puede ser negativo");
        }

        if(item.getQuantity() <= 0) {
            throw new IncorrectItemException("La cantidad debe ser mayor que 0");
        }

        for(Item existing : items) {
            boolean sameProduct = existing.getProduct().equals(item.getProduct());
            boolean samePrice = Double.compare(existing.getPrice(), item.getPrice()) == 0;

            if(sameProduct && samePrice) {
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                return;  
            }
        }
        items.add(item);
    }

    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }

}


