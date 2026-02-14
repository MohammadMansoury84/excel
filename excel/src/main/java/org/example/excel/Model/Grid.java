package org.example.excel.Model;

import java.lang.reflect.Array;

public class Grid {

    private int row;
    private int col;
    private Cell[][] grid;


    public Grid(int row,int col){
        this.row=row;
        this.col=col;
        grid=new Cell[row][col];
    }


    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public Cell[][] getGrid() {
        return grid;
    }

    public void setGrid(Cell[][] grid) {
        this.grid = grid;
    }
}
