package MusicPlayer.Managers;

import MusicPlayer.device.IAudioOutputDevice;
import MusicPlayer.enums.DeviceType;
import MusicPlayer.factories.DeviceFactory;

public class DeviceManager {
    private static  DeviceManager instance = null;
    private IAudioOutputDevice currentOutputDevice;

    private DeviceManager(){
        currentOutputDevice = null;
    }

    public static synchronized DeviceManager getInstance(){
        if(instance == null){
            instance = new DeviceManager();
        }

        return instance;
    }

    public void connect(DeviceType deviceType){

        currentOutputDevice = DeviceFactory.createDevice(deviceType);

        switch (deviceType) {
            case BLUETOOTH:
                System.out.println("Bluetooth device connected ");
                break;
            case WIRED:
                System.out.println("Wired device connected ");
                break;
            case HEADPHONES:
                System.out.println("Headphones connected ");
                break;
        }
    }

    public IAudioOutputDevice getOutputDevice(){
        if(currentOutputDevice == null){
            throw new RuntimeException("No output device connected");
        }

        return currentOutputDevice;
    }

    public boolean hasOutputDevice(){
        return currentOutputDevice != null;
    }

    
}
