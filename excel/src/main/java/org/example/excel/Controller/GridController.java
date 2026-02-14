package org.example.excel.Controller;

import org.example.excel.Model.Cell;
import org.example.excel.Model.Grid;

public class GridController {
    private static GridController instance;
    private Grid grid;

    public static GridController getGridController() {
        if (instance == null) instance = new GridController();
        return instance;
    }

    public Grid createGrid(int rows, int cols) {
        grid = new Grid(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid.getGrid()[i][j] = new Cell();
            }
        }
        return grid;
    }

    public Grid getGrid() {
        return grid;
    }
}
