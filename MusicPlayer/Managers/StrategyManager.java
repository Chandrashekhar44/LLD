package MusicPlayer.Managers;

import MusicPlayer.Strategies.CustomQueueStrategy;
import MusicPlayer.Strategies.PlayStrategy;
import MusicPlayer.Strategies.RandomPlayStrategy;
import MusicPlayer.Strategies.SequentialPlayStrategy;
import MusicPlayer.enums.PlayStrategyType;

public class StrategyManager {
    private static StrategyManager instance = null;
    private SequentialPlayStrategy sequentialStrategy;
    private RandomPlayStrategy randomPlayStrategy ;
    private CustomQueueStrategy customQueueStrategy;

    public StrategyManager(){
        sequentialStrategy = new SequentialPlayStrategy();
        randomPlayStrategy = new RandomPlayStrategy();
        customQueueStrategy = new CustomQueueStrategy();

    }

    public static synchronized StrategyManager getInstance(){
        if(instance == null){
            instance = new StrategyManager();
        }

        return instance;
    }

    public PlayStrategy getStrategy(PlayStrategyType type){
        if(type == PlayStrategyType.SEQUENTIAL){
            return sequentialStrategy;
        }else if(type == PlayStrategyType.RANDOM){
            return randomPlayStrategy;
        }else{
            return customQueueStrategy;
        }
    }
    
}
