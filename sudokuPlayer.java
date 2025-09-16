import java.util.Scanner;


public class sudokuPlayer {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        sudokuGrid grid = new sudokuGrid();
        System.out.println("Welcome to Sudoku!");
        System.out.println("How big of a grid do you want to play on? (2-9)> ");
        int gridSize = scnr.nextInt();  
        grid.newGrid(gridSize);
        scnr.close();
    }
}
