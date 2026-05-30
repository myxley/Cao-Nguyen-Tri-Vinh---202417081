package hust.soict.ite6.aims.cart;

import hust.soict.ite6.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javax.naming.LimitExceededException;
import javax.swing.*;

public class Cart {
	
	public static final int MAX_NUMBERS_ORDERED = 20;
	private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

	public void addMedia(Media media) throws LimitExceededException {
		if (!itemsOrdered.contains(media)) {
			if(itemsOrdered.size() < MAX_NUMBERS_ORDERED){
				itemsOrdered.add(media);
				System.out.println("Added " + media.getTitle());
			}
			else throw new LimitExceededException("ERROR: The number of media has reached its limit");
		}
		else JOptionPane.showMessageDialog(null, "Item already added", "Alert", JOptionPane.ERROR_MESSAGE);

	}
	
	public void removeMeida (Media media) {
		if(itemsOrdered.contains(media)) itemsOrdered.remove(media);
		else System.out.println("This item is not in the cart yet");
	}

	public void clearCart() {
		itemsOrdered.clear();
	}

	public float totalCost() {
		float result = 0f;
		for (Media media : itemsOrdered) {
			if (media != null) result += media.getCost();
		}
		return result;
	}

	public ObservableList<Media> getItemsOrdered(){
		return itemsOrdered;
	}

	public void displayCartItems() {
		int count = 1;
		for (Media media : itemsOrdered) {
			System.out.println(count + " ".repeat(10) + media.getTitle() + " ".repeat(30 - media.getTitle().length()) + media.getCost());
			count++;
		}
	}

	public void sortByTitleCost() {
		Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
	}

	public void sortByCostTitle() {
		Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
	}

	public int numberOfMedias() {
		return itemsOrdered.size();
	}
	public void print() {
		System.out.println("*********************CART*********************");
		System.out.println("Ordered Items:");
		for (Media d : itemsOrdered) if (d != null) System.out.println(d.toString());
		System.out.println("Total cost: " + totalCost() + "$");
		System.out.println("**********************************************");
	}

}
