package org.example;


/*Mandatory:
● initGame(N)

This will initialize the game with a battlefield of size NxN. Where the left half of
N/2xN will be assigned to PlayerA and the right half will be assigned to PlayerB
● addShip(id, size, x position PlayerA, y position PlayerA, x position PlayerB, y position
PlayerB)
This will add a ship of given size at the given coordinates in both the player’s
fleet.
● startGame()

This will begin the game, where PlayerA will always take the first turn. The output
of each step should be printed clearly in the console.
For eg.
PlayerA’s turn: Missile fired at (2, 4). “Hit”. PlayerB’s ship with id “SH1”
destroyed.
PlayerB’s turn: Missile fired at (6, 1). “Miss”


 */


/*

    1. Board  - row * col

   2. Player -

   3. Ship   -

   4. ShipStatus  - Active, Destroyed

   4. Cordinates  -> row , col

     x,y    x +1,y
   x,y-1  x+1,y-1

 */


import org.example.batleShip.controller.Game;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Game game= new Game();
        game.initGame(4);
        game.addShip("SH-1",2,0,0,0,2);
        game.startGame();
    }
}