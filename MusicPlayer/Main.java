package MusicPlayer;

import MusicPlayer.enums.DeviceType;
import MusicPlayer.enums.PlayStrategyType;

public class Main {
    public static void main(String[] args) {
        try {
            MusicPlayerApplication application = MusicPlayerApplication.getInstance();

            application.createSongInLibrary("Shape of You", "Ed Sheeran", "/music/shape_of_you.mp3");
            application.createSongInLibrary("Blinding Lights", "The Weeknd", "/music/blinding_lights.mp3");
            application.createSongInLibrary("Perfect", "Ed Sheeran", "/music/perfect.mp3");
            application.createSongInLibrary("Believer", "Imagine Dragons", "/music/believer.mp3");
            application.createSongInLibrary("Someone Like You", "Adele", "/music/someone_like_you.mp3");
            application.createSongInLibrary("Levitating", "Dua Lipa", "/music/levitating.mp3");
            application.createSongInLibrary("Stay", "The Kid LAROI, Justin Bieber", "/music/stay.mp3");

            application.createPlaylist("English Hits");
            application.addSongToPlaylist("English Hits", "Shape of You");
            application.addSongToPlaylist("English Hits", "Blinding Lights");
            application.addSongToPlaylist("English Hits", "Perfect");
            application.addSongToPlaylist("English Hits", "Believer");
            application.addSongToPlaylist("English Hits", "Someone Like You");
            application.addSongToPlaylist("English Hits", "Levitating");

            application.connectAudioDevice(DeviceType.BLUETOOTH);

            application.playSingleSong("Stay");
            application.pauseCurrentSong("Stay");
            application.playSingleSong("Stay");

            System.out.println("\n-- Sequential Playback --\n");
            application.selectPlayStrategy(PlayStrategyType.SEQUENTIAL);
            application.loadPlaylist("English Hits");
            application.playAllTracksInPlaylist();

            System.out.println("\n-- Random Playback --\n");
            application.selectPlayStrategy(PlayStrategyType.RANDOM);
            application.loadPlaylist("English Hits");
            application.playAllTracksInPlaylist();

            System.out.println("\n-- Custom Queue Playback --\n");
            application.selectPlayStrategy(PlayStrategyType.CUSTOM_QUEUE);
            application.loadPlaylist("English Hits");
            application.queueSongNext("Shape of You");
            application.queueSongNext("Levitating");
            application.playAllTracksInPlaylist();

            System.out.println("\n-- Play Previous in Sequential --\n");
            application.selectPlayStrategy(PlayStrategyType.SEQUENTIAL);
            application.loadPlaylist("English Hits");
            application.playAllTracksInPlaylist();

            application.playPreviousTrackInPlaylist();
            application.playPreviousTrackInPlaylist();

        } catch (Exception error) {
            System.err.println("Error: " + error.getMessage());
        }
    }
}
