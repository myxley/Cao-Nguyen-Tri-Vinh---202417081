package hust.soict.ite6.aims.media;
import java.util.*;

import javax.sound.midi.Track;

public class CompactDisc extends Disc implements Playable {

    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public String getArtist() {
        return artist;
    }

    public CompactDisc(String title, String Category, float cost, int length, String director, String artist, ArrayList<Track> tracks) {
        super(title, category, cost, length, director);
        this.artist = artist;
        this.tracks = tracks;
        this.type = "CD";
    }

    public void addTrack(Track track) {
        if(!track.contains(track)) tracks.add(track);
        else System.out.println("This track is already in the list");
    }

    public void removeTrack(Track track){
        if(tracks.contains(track)) track.remove(track);
        else System.out.println("This track does not exist in the list");
    }

    public int getLength(){
        int sum = 0;
        for(Track track : tracks) sum += track.getLength();
        return sum;
    }

    public String toString(){
        String res = new String("");
        res += id + ". CD - " + title + " - " + category + " - " + director + " - " + artist + " - " + length + " - " + cost + "$\nList of tracks: \n";
        for (Track track : tracks) res += track.toString() + "\n";
        return res;
    }

    public void play(){
        for (Track track : tracks) track.play();
    }
}
