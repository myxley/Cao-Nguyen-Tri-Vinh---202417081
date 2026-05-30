package hust.soict.ite6.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2){
        if (m1.cost != m2.cost) return Float.compare(m1.cost, m2.cost);
        else return m1.title.compareTo(m2.title);
    }
}
