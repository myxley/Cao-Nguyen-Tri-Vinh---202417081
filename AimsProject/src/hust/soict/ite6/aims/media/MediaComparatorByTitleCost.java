package hust.soict.ite6.aims.media;
import java.util.*;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        if (!m1.title.equals(m2.title)) return m1.title.compareTo(m2.title);
        else return Float.compare(m1.cost,m2.cost);
    }
}