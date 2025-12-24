package org.example.batleShip.controller;

import org.junit.Assert;
import org.junit.Test;

public class GameTest {

    Game game;

    @Test
    public  void initGameTest(){
        game= new Game();
        game.initGame(4);
        Assert.assertEquals(game.board.getRow(),4);
        Assert.assertEquals(game.board.getCol(),4);
        Assert.assertNull(game.board.getPlayerList());
    }
}
