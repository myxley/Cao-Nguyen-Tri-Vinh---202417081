package hust.soict.ite6.aims.media;

public class Track implements Playable{
    private String title;
    private int length;

    public String getTitle(){
        return title;
    }

    public int getLength() {
        return length;
    }

    public Track(String title, int length){
        super();
        this.title = title;
        this.length = length;
    }

    public String toString(){
        return "Title: " + title + ". Length: " + length + "s";
    }

    public void play(){
        System.out.println("Playing track: " + this.getTitle());
        System.out.println("Track length: " + this.getLength());
    }

    public boolean equals(Object o){
        Track other = (Track)o;
        return this.title == other.title && this.length == other.length;
    }
}
