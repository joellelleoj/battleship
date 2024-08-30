package aopproject;

public class Grid{
    public static int xAchse = 10; 
    public static int yAchse = 10;
    //Repräsentation der Größe des Spielfeldes
    public static int[][] Cell_status;

    public boolean canplaceship(/*Cell cell, boolean Rotation*/){
        //"head" of the ship is placed on the cell, the rest of it goes down or right depending on rotation
        //checks the row of cells and the surroundings
        return true;
    }


    public boolean canShoot(/*Cell cell*/){
        //if (Cell_isempty) return false else return true
        return true;
    }

    public void updateGrid(int x, int y){
        //rep Status von Cell mit 0=leer 1=besitzt
        Cell_status[x][y] = 1;// OvO need the Cell methods to translate in here\ 
        //i also might add other statuses to show hits and water in GUI but unsure for now
    }

    public void setGrid(){
        Cell_status = new int[10][10];
    }

    public void getGrid(){
        //probably returns Cell_status array to use in GUI field updates
    }
}
