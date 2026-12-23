package MusicPlayer.device;

import MusicPlayer.Models.Song;
import MusicPlayer.outputDevice.HeadphonesAPI;

public class HeadphonesAdapter implements IAudioOutputDevice{
    private HeadphonesAPI headphonesApi;
    public HeadphonesAdapter(HeadphonesAPI api){
        this.headphonesApi = api;

    }

    @Override
    public void playAudio(Song song){
        String payload = song.getTitle() + "by" + song.getArtist();
        headphonesApi.playSoundViaHeadphones(payload);

    }

    
}
