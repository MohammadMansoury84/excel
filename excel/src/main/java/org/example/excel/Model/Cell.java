package org.example.excel.Model;

import javafx.scene.control.TextField;

import java.util.ArrayList;

public class Cell {
    private String rawContent;
    private double computedValue;
    private CellType type;
    private boolean hasError;
    private String errorMessage;
    private ArrayList<Cell> dependencies;
    private ArrayList<Cell> dependents;
    private TextField textField;


    public Cell(){
        dependencies=new ArrayList<>();
        dependents=new ArrayList<>();
        rawContent="-";
        type=CellType.EMPTY;
    }


    public String getRawContent() {
        return rawContent;
    }

    public void setRawContent(String rawContent) {
        this.rawContent = rawContent;
    }

    public double getComputedValue() {
        return computedValue;
    }

    public void setComputedValue(double computedValue) {
        this.computedValue = computedValue;
    }

    public CellType getType() {
        return type;
    }

    public void setType(CellType type) {
        this.type = type;
    }

    public boolean isHasError() {
        return hasError;
    }

    public void setHasError(boolean hasError) {
        this.hasError = hasError;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public ArrayList<Cell> getDependencies() {
        return dependencies;
    }

    public void setDependencies(ArrayList<Cell> dependencies) {
        this.dependencies = dependencies;
    }

    public TextField getTextField() {
        return textField;
    }

    public ArrayList<Cell> getDependents() {
        return dependents;
    }

    public void setDependents(ArrayList<Cell> dependents) {
        this.dependents = dependents;
    }

    public void setTextField(TextField textField) {
        this.textField = textField;
    }
}
