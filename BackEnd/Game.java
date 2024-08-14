package aopproject;

import java.util.Random;

public class Game implements GameIF{
    public boolean isPlayerOneStarting;

    @Override
    public void startGame(){
        //set all the cells to empty and start planning phase
        
    }

    @Override
    public void takeTurns(){
        boolean playorder = TossaCoin();
        if(playorder){
            System.out.println("Heads");
            System.out.println("Player 1 starts!");
            isPlayerOneStarting = true;
        }else{
            System.out.println("Heels");
            System.out.println("Player 2 starts!");
            isPlayerOneStarting = false;
        }
        while (!GameOver()){
            isPlayerOneStarting = !isPlayerOneStarting;
        }
    }
    
    @Override
    public boolean GameOver(){
        return true;
    }

    @Override
    public boolean TossaCoin(){
        //1 is heads 0 is heels
        Random random = new Random();
        boolean coin = random.nextBoolean();
        return coin;
    }

    @Override
    public void placeShip(/*Cell cell, Ship ship*/){
        Grid check = new Grid();
        boolean b = check.canplaceship(/*Cell cell*/);
        if (!b){
            System.err.println("Error! Field ist schon besitzt");
        }else{

        }
    }

    public void Shoot(/*Cell cell*/){
        //if cell hasnt been shot(revealed) yet do
    }


    //PlayerIF getPlayer1();
    //PlayerIF getPlayer2();
}
