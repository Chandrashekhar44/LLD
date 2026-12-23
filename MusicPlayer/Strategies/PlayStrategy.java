package MusicPlayer.Strategies;

import MusicPlayer.Models.Playlist;
import MusicPlayer.Models.Song;

public interface PlayStrategy {

    void setPlaylist(Playlist playlist);
    Song next();
    Song previous();
    boolean hasNext();
    boolean hasPrevious();
    default void addToNext(Song song){}



    
} 