package hust.soict.ite6.aims.media;
import java.util.*;

public class Book extends Media {

    private List<String> authors = new ArrayList<String>();

    public Book() {
        super();
        this.type = "Book";
    }

    public void addAuthor(String authorName) {
        if(!authors.contains(authorName))
            authors.add(authorName);
    }

    public void removeAuthor(String authorName) {
        if(authors.contains(authorName))
            authors.remove(authorName);
    }

    public String toString() {
        String s = "Book - " + this.getTitle() + " - " + this.getCategory() + " - Authors: ";
        for(String author: authors) {
            s += author + " ";
        }
        s += ": " + this.getCost() + "$";
        return s;
    }

}