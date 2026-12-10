package service;

import adt.LinkedBag;
import model.BotPlayer;
import model.Player;

// Holds every player in the current session looking up a name returns the existing Player
// (keeping their wins and history), or creates a new one if the name is new.
public class PlayerRegistry {
    private final LinkedBag<Player> players = new LinkedBag<>();

    public Player findPlayer(String name){
        for(Player p : getAllPlayers()){
            if(p.getName().equalsIgnoreCase(name)){
                return p;
            }
        }
        return null;
    }

    // Returns the existing player, or creates and stores a new one
    public Player getOrCreate(String name){
        Player p = findPlayer(name);
        if(p == null){
            p = new Player(name);
            players.addNewEntry(p);
        }
        return p;
    }

    public Player[] getAllPlayers(){
        Object[] items = players.toArray();
        Player[] result = new Player[items.length];
        for(int i = 0; i < items.length; i++){
            result[i] = (Player) items[i];
        }
        return result;
    }

    // Returns the bags current size
    public int size(){
        return players.getCurrentSize();
    }


    // Like getOrCreate, but crease a bot player for new names
    public Player getOrCreateBot(String name){
        Player p = findPlayer(name);
        if(p == null){
            p = new BotPlayer(name);
            players.addNewEntry(p);
        }
        return p;

    }

}
