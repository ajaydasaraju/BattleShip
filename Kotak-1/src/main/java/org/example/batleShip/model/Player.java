package org.example.batleShip.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Player {

    Integer playerId;
    String playerName;
    List<Ship> shipList= new ArrayList<>();
    List<CoOrdinates> coOrdinatesList;

    public  Player(Integer playerId, String playerName){
        this.playerId=playerId;
        this.playerName=playerName;
    }
}
