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
            throw new IncorrectItemException("Item cannot be null");
        }

        if(item.getPrice() < 0) {
            throw new IncorrectItemException("Price must be greater or equal to zero");
        }

        if(item.getQuantity() <= 0) {
            throw new IncorrectItemException("Quantity must be greater than zero");
        }

        // Check if product already exists in the list
        for(Item existingItem : items) {
            if(existingItem.getProduct().getId() == item.getProduct().getId()) {
                if(existingItem.getPrice() == item.getPrice()) {
                    // Same product and same price -> increment quantity
                    existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                    return;
                }
                // Same product but different price -> add as new item
            }
        }

        // Add new item if product not found or price differs
        items.add(item);
    }

    /*
     * Setters/getters
     */
    public Collection<Item> getItems() {
        return this.items;
    }

}


