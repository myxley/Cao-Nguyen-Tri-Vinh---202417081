package hust.soict.ite6.aims.media;

public class DigitalVideoDisc extends Disc implements Playable{

    public DigitalVideoDisc(String title){
        super();
        this.title = title;
        this.type = "DVD";
    }

    public DigitalVideoDisc(String title, String category, float cost){
        super(title, category, cost);
        this.type = "DVD";
    }

    public DigitalVideoDisc(String title, String category, String director, float cost){
        super(title, category, cost);
        this.director = director;
        this.type = "DVD";
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, cost, length, director);
        this.type = "DVD";
    }

    public String toString() {
        return id + ". DVD - " + title + " - " + category + " - " + director + " - " + length + ": " + cost + "$";
    }

    public void play() {
        System.out.println("Playing DVD: " + this.getTitle());
        System.out.println("DVD length: " + this.getLength());
    }
}
