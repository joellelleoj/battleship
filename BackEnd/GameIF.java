package aopproject;

public interface GameIF {
    void startGame();
    void takeTurns();
    boolean GameOver();
    boolean TossaCoin();
    
    void placeShip(/*Cell cell, Ship ship*/);

    //PlayerIF getPlayer1();
    //PlayerIF getPlayer2();
}
