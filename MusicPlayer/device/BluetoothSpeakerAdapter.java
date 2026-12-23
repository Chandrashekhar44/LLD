package MusicPlayer.device;

import MusicPlayer.Models.Song;
import MusicPlayer.outputDevice.BluetoothSpeakerAPI;

public class BluetoothSpeakerAdapter implements IAudioOutputDevice{

    private BluetoothSpeakerAPI bluetoothApi;

    public BluetoothSpeakerAdapter(BluetoothSpeakerAPI api){
        this.bluetoothApi = api;
    }

    @Override
    public void playAudio(Song song){
        String payload = song.getTitle()+ " by " +song.getArtist();
        bluetoothApi.playSoundViaSpeaker(payload);

    }

    
}
