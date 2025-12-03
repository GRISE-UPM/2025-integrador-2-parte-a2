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
		if(item.getPrice()<0){
			throw new IncorrectItemException("El precio es incorrecto");
		}
		if(item.getQuantity()<=0){
			throw new IncorrectItemException("La cantidad es incorrecta");
		}
		for(Item i : items){
			if(i.getProduct().getId() == item.getProduct().getId()){
				if(i.getPrice() == item.getPrice()){
					i.setQuantity(i.getQuantity() + item.getQuantity());
					return;
				}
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

