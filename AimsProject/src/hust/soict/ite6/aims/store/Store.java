package hust.soict.ite6.aims.store;

import hust.soict.ite6.aims.media.Media;
import java.util.ArrayList;

public class Store {
	public static final int STORE_CAPACITY = 3000;
	private ArrayList<Media> itemsInStore = new ArrayList<Media>();

	public ArrayList<Media> getItemsInStore(){
		return itemsInStore;
	}

	public void addMedia(Media media){
		if(!itemsInStore.contains(media)) itemsInStore.add(media);
		else System.out.println("This item is already added");
	}

	public void removeMedia(Media media){
		itemsInStore.remove(media);
	}

	public void print(){
		for(Media m : itemsInStore) if (m != null) System.out.println(m.toString());;
	}

}

