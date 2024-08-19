package aopprojecttest.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ComputerPlayer extends Player {
	private Random random;	
	
	public ComputerPlayer(String name) {
		super("Computer");
		this.random = new Random();
	}

	public void placeShipsAutomatically() {
		int[] shipSizes = {5, 4, 4, 3, 3, 3, 2, 2, 2, 2}; // Ship sizes

        for (int size : shipSizes) {
            boolean placed = false;
            while (!placed) {
                int row = random.nextInt(10);
                int col = random.nextInt(10);
                boolean isHorizontal = random.nextBoolean();

                if (getGrid().canPlaceShip(row, col, size, isHorizontal)) {
                    Ship ship = new Ship(size);
                    getGrid().placeShip(ship, row, col, isHorizontal);
                    placed = true;
                }
            }
        }
    }

    public Cell chooseCellToAttack(Grid opponentGrid) {
        List<Cell> availableCells = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Cell cell = opponentGrid.getCell(i, j);
                if (!cell.isHit()) {
                    availableCells.add(cell);
                }
            }
        }
        return availableCells.get(random.nextInt(availableCells.size()));
    }
}