package programs;

import java.util.*;

class Cell {
    int x, y;

    Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cell)) return false;
        Cell cell = (Cell) o;
        return x == cell.x && y == cell.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return x + ", " + y;
    }
}

class Board {
    private Set<Cell> liveCells;
    private List<Cell> insertionOrder; // keeps track of input order

    Board(Set<Cell> initialCells) {
        this.liveCells = new HashSet<>(initialCells);
        this.insertionOrder = new ArrayList<>(initialCells);
    }

    private int countLiveNeighbours(Cell cell) {
        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},          {0, 1},
            {1, -1}, {1, 0}, {1, 1}
        };

        int count = 0;
        for (int[] d : directions) {
            Cell neighbour = new Cell(cell.x + d[0], cell.y + d[1]);
            if (liveCells.contains(neighbour)) {
                count++;
            }
        }
        return count;
    }

    public Set<Cell> nextGeneration() {
        Set<Cell> newLiveCells = new HashSet<>();
        List<Cell> newOrder = new ArrayList<>();
        Set<Cell> cellsToCheck = new LinkedHashSet<>();

        for (Cell cell : liveCells) {
            cellsToCheck.add(cell);
            int[][] directions = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},          {0, 1},
                {1, -1}, {1, 0}, {1, 1}
            };
            for (int[] d : directions) {
                cellsToCheck.add(new Cell(cell.x + d[0], cell.y + d[1]));
            }
        }

        for (Cell cell : insertionOrder) {
            int neighbours = countLiveNeighbours(cell);
            if (liveCells.contains(cell)) {
                if (neighbours == 2 || neighbours == 3) {
                    newLiveCells.add(cell);
                    newOrder.add(cell);
                }
            }
        }

        for (Cell cell : cellsToCheck) {
            if (!liveCells.contains(cell)) {
                int neighbours = countLiveNeighbours(cell);
                if (neighbours == 3) {
                    if (!newLiveCells.contains(cell)) {
                        newLiveCells.add(cell);
                        newOrder.add(cell);
                    }
                }
            }
        }

        this.liveCells = newLiveCells;
        this.insertionOrder = newOrder;
        return new LinkedHashSet<>(newOrder);
    }

    public void printBoard() {
        for (Cell c : insertionOrder) {
            System.out.println(c);
        }
    }
}


public class GameOfLife {
    public static void main(String[] args) {
    	
        Set<Cell> initial = new LinkedHashSet<>();
//      Block pattern - Still life
        
//        initial.add(new Cell(1, 1));
//        initial.add(new Cell(1, 2));
//        initial.add(new Cell(2, 1));
//        initial.add(new Cell(2, 2));
        
//      Boat pattern - Still life
        
        initial.add(new Cell(0, 1));
        initial.add(new Cell(1, 0));
        initial.add(new Cell(2, 1));
        initial.add(new Cell(0, 2));
        initial.add(new Cell(1, 2));

//      Blinker pattern - oscillator
        
//        initial.add(new Cell(1, 1));
//        initial.add(new Cell(1, 0));
//        initial.add(new Cell(1, 2));
        
//      Toad pattern - two phase oscillator
        
//        initial.add(new Cell(1, 1));
//        initial.add(new Cell(1, 2));
//        initial.add(new Cell(1, 3));
//        initial.add(new Cell(2, 2));
//        initial.add(new Cell(2, 3));
//        initial.add(new Cell(2, 4));
        
        Board board = new Board(initial);


        System.out.println("Initial:");
        board.printBoard();

        System.out.println("\nNext Generation:");
        Set<Cell> next = board.nextGeneration();
        for (Cell c : next) {
            System.out.println(c);
        }
    }
}
