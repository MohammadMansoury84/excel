package org.example.excel.Controller;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import org.example.excel.Model.*;

import java.util.ArrayList;

public class FormulaEvaluator {
    private static FormulaEvaluator instance;
    public GridPane grid;

    public static FormulaEvaluator getFormulaEvaluator() {
        if (instance == null) instance = new FormulaEvaluator();
        return instance;
    }

    public double evaluate(String expression, Cell cell){
        Stack<Character> characterStack=new Stack<>();
        Stack<Double>number=new Stack<>();
        StringBuilder outPut=new StringBuilder();



        if (isFormula(expression)) {
            for (int i = 0; i < expression.length(); i++) {
                if (expression.charAt(i) == '(') {
                    characterStack.push(expression.charAt(i));
                }
                else if (expression.charAt(i) == ')') {
                    while (!characterStack.isEmpty() && characterStack.top() != '(') {
                        outPut.append(" ");
                        outPut.append(characterStack.pop());
                    }
                    if (!characterStack.isEmpty() && characterStack.top() == '(') {
                        characterStack.pop();
                    }
                }

                if (Character.isLetter(expression.charAt(i))){
                    char colLetter = expression.charAt(i);
                    int j = i + 1;

                    StringBuilder rowStr = new StringBuilder();

                    while (j < expression.length() && Character.isDigit(expression.charAt(j))) {
                        rowStr.append(expression.charAt(j));
                        j++;
                    }
                    i = j - 1;

                    int rowIndex = findRowCell(rowStr.toString());
                    int colIndex = findCellCol(colLetter);

                    String num = getNumberOfCell(rowIndex + 1, colIndex + 1);
                    Cell depCell = getCellOfGrid(rowIndex, colIndex);



                    if (num != null && !num.isEmpty()) {
                        outPut.append(num).append(" ");
                    }


                    if (depCell != null) {
                        if (!depCell.getDependents().contains(cell)) {
                            depCell.getDependents().add(cell);
                        }
                    }


                    continue;
                }

                else {
                    if (!isOperator(expression.charAt(i))) {
                        outPut.append(expression.charAt(i));
                    } else {
                        outPut.append(" ");

                        if (characterStack.isEmpty()) {
                            characterStack.push(expression.charAt(i));
                        } else {
                            if (precedence(characterStack.top()) >= precedence(expression.charAt(i))) {
                                outPut.append(" ");
                                outPut.append(characterStack.pop());
                                outPut.append("  ");
                                characterStack.push(expression.charAt(i));
                            } else {
                                characterStack.push(expression.charAt(i));
                            }
                        }
                    }
                }
            }


            while (!characterStack.isEmpty()) {
                outPut.append(" ");
                outPut.append(characterStack.pop());
            }

            String postfixString = outPut.toString().trim();
            String[] tokens = postfixString.split("\\s+");
            ArrayList<String> tokenList = new ArrayList<>();
            for (String token : tokens) {
                tokenList.add(token);
            }

            for (String token : tokenList) {
                if (!isOperator(token.charAt(0)) || token.length() > 1) {
                    number.push(Double.valueOf(token));
                } else {

                    double num2 = number.pop();
                    double num1 = number.pop();
                    switch (token.charAt(0)) {
                        case '+':
                            number.push(num1 + num2);
                            break;
                        case '-':
                            number.push(num1 - num2);
                            break;
                        case '*':
                            number.push(num1 * num2);
                            break;
                        case '/':
                            number.push(num1 / num2);
                            break;
                    }
                }
            }
            cell.setType(CellType.FORMULA);

        }

        else {
            if (isNumber(expression)){
                number.push(Double.parseDouble(expression));
                cell.setType(CellType.NUMBER);
            }
            else {
                cell.setType(CellType.ERROR);
            }
        }

        return number.pop();

    }

    private boolean isOperator(char ch) {
        return (ch == '+' || ch == '-' || ch == '*' || ch == '/');
    }

    private int precedence(char op){
        switch(op){
            case '+': case '-': return 1;
            case '*': case '/': return 2;
        }
        return 0;
    }

    private boolean isFormula(String input) {

        if (isNumber(input)) return false;


        if (input.matches(".*[+\\-*/()].*")) return true;


        if (input.matches("[A-Z]+[1-9][0-9]*")) return true;


        return false;
    }



    private boolean isNumber(String input) {
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private int findCellCol(char col){
        int result = 0;
        result = result * 26 + (col - 'A' + 1);
        return result - 1;
    }

    private int findRowCell(String row){
        return Integer.valueOf(row)-1;
    }

    private String getNumberOfCell(int row, int col) {
        for (Node node : grid.getChildren()) {

            Integer nodeRow = GridPane.getRowIndex(node);
            Integer nodeCol = GridPane.getColumnIndex(node);

            if (nodeRow == null) nodeRow = 0;
            if (nodeCol == null) nodeCol = 0;

            if (nodeRow == row && nodeCol == col) {

                if (node instanceof TextField) {
                    return ((TextField) node).getText();
                }
            }
        }
        return null;
    }

    private Cell getCellOfGrid(int row, int col) {
        Grid grid=GridController.getGridController().getGrid();
        return grid.getGrid()[row][col];
    }

    public void updateDependents(Cell cell) {
        if (!cell.getRawContent().isEmpty()) {
            Queue<Cell> queue = new Queue<>();
            queue.enQueue(cell);

            while (!queue.isEmpty()) {
                Cell current = queue.deQueue();

                for (Cell dep : current.getDependents()) {
                    double value = evaluate(dep.getRawContent(), dep);

                    if (dep.getTextField() != null) {
                        dep.getTextField().setText(String.valueOf(value));
                    }
                    dep.setComputedValue(value);

                    for (Cell dependent : dep.getDependents()) {
                        queue.enQueue(dependent);
                    }
                }
            }
        }
    }

    public void autoFill(String sourceCellName, String startTarget, String endTarget) {

        int[] srcIndex = parseCellName(sourceCellName);
        int[] startIndex = parseCellName(startTarget);
        int[] endIndex = parseCellName(endTarget);

        Cell srcCell = getCellOfGrid(srcIndex[0], srcIndex[1]);
        if (srcCell == null) return;

        String rawContent = srcCell.getRawContent();
        CellType type = srcCell.getType();

        for (int r = startIndex[0]; r <= endIndex[0]; r++) {
            for (int c = startIndex[1]; c <= endIndex[1]; c++) {
                Cell targetCell = getCellOfGrid(r, c);
                if (targetCell == null) continue;
                targetCell.setRawContent(rawContent);
                if(type.equals(CellType.FORMULA)) {
                    double value = evaluate(rawContent, targetCell);


                    if (targetCell.getTextField() != null) {
                        targetCell.getTextField().setText(String.valueOf(value));
                    }

                    targetCell.setComputedValue(value);
                }
                else {
                    targetCell.getTextField().setText(String.valueOf(rawContent));
                }
            }
        }
    }

    private int[] parseCellName(String name) {
        char colLetter = name.charAt(0);
        String rowStr = name.substring(1);

        int row = Integer.parseInt(rowStr) - 1;
        int col = colLetter - 'A';

        return new int[]{row, col};
    }











}
