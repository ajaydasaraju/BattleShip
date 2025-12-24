package org.example.batleShip.controller;

import org.example.batleShip.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {

    int boardSize;
    GameStatus gameStatus;

    Board board;

    public void initGame(int boardSize){
        board = new Board(boardSize,boardSize, getPlayersList(boardSize));
    }

    public void startGame(){
        gameStatus=GameStatus.IN_PROGRESS;
        Player playerA=board.getPlayerList().get(0);
        Player playerB= board.getPlayerList().get(1);
        Player playerTurn= playerA;
        Player oppositePlayer=playerB;
        Scanner scanner= new Scanner(System.in);
        while(gameStatus==GameStatus.IN_PROGRESS){
            System.out.println("Enter the fire Coordinates : ");
            /*
            RanDom x= new RanDom(size);
            RanDom y= new RanDom(size);
             */
            int x= scanner.nextInt();
            int y= scanner.nextInt();
            System.out.println(""+playerTurn.getPlayerName()+" turn : Missile fired at ("+x+" , "+y+")");
            CoOrdinates coOrdinates= new CoOrdinates(x,y);
            if(oppositePlayer.getShipList().get(0).getCoOrdinatesList().contains(coOrdinates)){
                oppositePlayer.getShipList().get(0).setShipStatus(ShipStatus.DESTROYED);
                gameStatus=GameStatus.WON;
                System.out.println(""+playerTurn.getPlayerName()+" turn : Missile fired at ("+x+" , "+y+")" + " Hit. "+oppositePlayer.getPlayerName() + "ship with id : "+oppositePlayer.getShipList().get(0).getShipId()+ "destroyed.");

            }else{
                System.out.println(""+playerTurn.getPlayerName()+" turn : Missile fired at ("+x+" , "+y+")" +" : Miss" );
            }
            Player temp=oppositePlayer;
            oppositePlayer=playerTurn;
            playerTurn=temp;
            }
         }

    /*

    (0,0) (0,1) | (0,2) (0,4)
    (1,0) (1,1) | (1,3) (1,4)
    (2,0) (2,1) | (2,3) (2,3)
    (3,0) (3,1) | (3,3) (3,4)
    (4,0) (4,1) | (4,3) (4,4)
     */

    public  void addShip(String shipId , int size, int playerAX, int playerAY, int playerBX, int playerBY){

        List<Player> playerList= board.getPlayerList();
         Player playerA= playerList.get(0);
        playerA.getShipList().add(onBoardingShip(shipId,size,playerAX,playerAY, playerA.getCoOrdinatesList()));
         Player playerB= playerList.get(1);
        playerB.getShipList().add(onBoardingShip(shipId,size,playerBX,playerBY, playerB.getCoOrdinatesList()));
    }

    private Ship onBoardingShip(String shipId, int size, int x, int y , List<CoOrdinates> coOrdinatesList){
        int maxX=x+size;
        int MaxY=y+size;
        //(2, 0,0, 0, 3)
        List<CoOrdinates> shipCoOrdinates= new ArrayList<>();
        for(int i=x;i<maxX ; i++){
            for(int j=y;j<MaxY;j++){
                CoOrdinates coOrdinates= new CoOrdinates(i,j);
                if(coOrdinatesList.contains(coOrdinates)){
                    shipCoOrdinates.add(coOrdinates);
                }else{
                   throw new RuntimeException("CoOrdinates are overlapping");
                }
            }
        }
        Ship ship= new Ship(shipId,size, ShipStatus.ACTIVE,shipCoOrdinates);
      return  ship;
    }

    private List<Player> getPlayersList(int size){
        Player playerA= new Player(1,"Player-A");
        Player playerB= new Player(2, "Player-B");
        List<Player> playerList= new ArrayList<>();
        playerA.setCoOrdinatesList(getCoOrdinates(size,size/2,0));
        playerB.setCoOrdinatesList(getCoOrdinates(size,size,size/2));
        playerList.add(playerA);
        playerList.add(playerB);
        return playerList;
    }

    private List<CoOrdinates> getCoOrdinates(int row,int col, int start){
        List<CoOrdinates> coOrdinatesList= new ArrayList<>();
        for(int i=0;i<row;i++){
            for(int j=start;j<col;j++){
                CoOrdinates coOrdinates= new CoOrdinates(i,j);
                coOrdinatesList.add(coOrdinates);
            }
        }
        return  coOrdinatesList;
    }
}
