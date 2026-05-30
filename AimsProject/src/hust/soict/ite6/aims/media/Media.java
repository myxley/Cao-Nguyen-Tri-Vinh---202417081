package hust.soict.ite6.aims.media;
import java.util.*;

public abstract class Media {

    protected int id = 0;
    protected String title;
    protected String category;
    protected float cost;
    protected String type;
    private static int nbMedias = 0;
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

    public String getType() {
        return type;
    }

    public Media() {
        super();
        nbMedias++;
        this.id = nbMedias;
    }

    public Media(String title, String category, float cost){
        super();
        this.title = title;
        this.category = category;
        this.cost = cost;
        nbMedias++;
        this.id = nbMedias;
    }

    public boolean isMatch(String keywords){
        String[] words = keywords.split(" ");
        for(String w : words) if (title.tolowerCase().contains(w)) return true;
        return false;
    }

    public boolean equals(Object obj) {
        Media media = (Media) obj;
        return this.title == other.title;
    }

}