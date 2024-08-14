package aopproject;

import java.util.ArrayList;

public class Player{
    private ArrayList ships;

    public void placeships(){

    }

    public void attack(){

    }
    
    
    public boolean isaLoser(){
        if (ships.isEmpty()){
            return true;
        }else{
            return false;
        }
    }
}
