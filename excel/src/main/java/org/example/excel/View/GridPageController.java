package org.example.excel.View;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.effect.InnerShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import org.example.excel.Controller.FormulaEvaluator;
import org.example.excel.Controller.GridController;
import org.example.excel.Model.Cell;
import org.example.excel.Model.CellType;
import org.example.excel.Model.Grid;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class GridPageController implements Initializable {

    @FXML
    private ScrollPane scrollPane;

    @FXML
    private GridPane excelGrid;

    @FXML
    private Pane overlayPane;

    private int sourceRow = -1, sourceCol = -1;
    private final List<TextField> highlightedCells = new ArrayList<>();
    private Label autoFillHandle;
    private TextField sourceTextField;
    private boolean isAutoFillDragging = false;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        FormulaEvaluator.getFormulaEvaluator().grid = excelGrid;

        excelGrid.setHgap(3);
        excelGrid.setVgap(3);
        excelGrid.setStyle("-fx-background-color: linear-gradient(to bottom right, #0d1b2a, #1b263b);");

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPannable(true);
        scrollPane.setStyle("-fx-background: #0d1b2a; -fx-border-color: #415a77; -fx-border-width: 2;");

        renderGrid();
        setupResizeListener();
    }

    private void setupResizeListener() {
        scrollPane.widthProperty().addListener((obs, oldVal, newVal) -> adjustCellSizes());
        scrollPane.heightProperty().addListener((obs, oldVal, newVal) -> adjustCellSizes());
    }

    private void adjustCellSizes() {
        double scrollPaneWidth = Math.max(0, scrollPane.getWidth() - 60);
        double scrollPaneHeight = Math.max(0, scrollPane.getHeight() - 60);
        Grid grid = GridController.getGridController().getGrid();
        int cols = grid.getCol();
        int rows = grid.getRow();

        if (cols <= 0 || rows <= 0) return;

        double cellWidth = Math.max(90, (scrollPaneWidth - 50) / cols);
        double cellHeight = Math.max(35, (scrollPaneHeight - 40) / rows);

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                Node node = getNodeFromGridPane(excelGrid, j, i);
                if (node instanceof TextField tf) {
                    tf.setPrefWidth(cellWidth);
                    tf.setPrefHeight(cellHeight);
                }
            }
        }

        for (int col = 0; col < cols; col++) {
            Node node = getNodeFromGridPane(excelGrid, col + 1, 0);
            if (node instanceof Label label) label.setPrefWidth(cellWidth);
        }
        for (int row = 0; row < rows; row++) {
            Node node = getNodeFromGridPane(excelGrid, 0, row + 1);
            if (node instanceof Label label) label.setPrefHeight(cellHeight);
        }


        updateAutoFillHandlePosition();
    }

    private void updateAutoFillHandlePosition() {
        if (autoFillHandle != null && sourceTextField != null) {
            var bounds = sourceTextField.localToParent(sourceTextField.getBoundsInLocal());
            autoFillHandle.setLayoutX(bounds.getMaxX() - 20);
            autoFillHandle.setLayoutY(bounds.getMaxY() - 20);
        }
    }

    private void renderGrid() {
        Grid grid = GridController.getGridController().getGrid();
        int rows = grid.getRow();
        int cols = grid.getCol();

        excelGrid.getChildren().clear();

        DropShadow headerGlow = new DropShadow();
        headerGlow.setColor(Color.rgb(123, 97, 255, 0.8));
        headerGlow.setRadius(15);

        DropShadow cellGlow = new DropShadow();
        cellGlow.setColor(Color.rgb(76, 201, 240, 0.6));
        cellGlow.setRadius(10);

        Glow neonGlow = new Glow(0.3);


        for (int col = 0; col < cols; col++) {
            Label label = createColumnHeader(String.valueOf((char) ('A' + col)));
            label.setEffect(headerGlow);
            excelGrid.add(label, col + 1, 0);
        }


        for (int row = 0; row < rows; row++) {
            Label label = createRowHeader(String.valueOf(row + 1));
            label.setEffect(headerGlow);
            excelGrid.add(label, 0, row + 1);
        }


        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                TextField tf = createModernTextField();
                tf.setPrefWidth(90);
                tf.setPrefHeight(35);

                Cell cell = grid.getGrid()[i][j];
                cell.setTextField(tf);


                if (cell.getRawContent() != null && !cell.getRawContent().isEmpty()) {
                    try {
                        if (!isString(cell.getRawContent())) {
                            double result = FormulaEvaluator.getFormulaEvaluator().evaluate(cell.getRawContent(), cell);
                            tf.setText(String.valueOf(result));
                            cell.setComputedValue(result);
                        } else {
                            tf.setText(cell.getRawContent());
                        }
                    } catch (Exception ex) {
                        tf.setText(cell.getRawContent());
                    }
                }


                setupCellEvents(tf, cell, cellGlow, neonGlow, i, j);


                excelGrid.add(tf, j + 1, i + 1);
            }
        }

        adjustCellSizes();
    }

    private void setupCellEvents(TextField tf, Cell cell, DropShadow cellGlow, Glow neonGlow, int row, int col) {
        tf.setUserData(new CellInfo(row, col, tf.getText()));

        tf.setOnAction(e -> handleCellCommit(tf, cell));

        tf.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                String currentText = tf.getText();
                tf.setUserData(new CellInfo(row, col, currentText));


                tf.setText("");

                applyFocusStyle(tf, cellGlow, neonGlow);

                createAutoFillHandle(tf, row, col);

            } else {
                if (!isAutoFillDragging) {
                    handleCellCommit(tf, cell);
                }
                applyNormalStyle(tf);

                removeAutoFillHandle();
            }
        });
        tf.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1) {
                tf.selectAll();
            }
        });

        tf.setOnMouseEntered(e -> {
            if (!tf.isFocused()) tf.setStyle(getHoverStyle());
        });

        tf.setOnMouseExited(e -> {
            if (!tf.isFocused()) applyNormalStyle(tf);
        });
    }



    private void createAutoFillHandle(TextField tf, int row, int col) {
        removeAutoFillHandle();

        autoFillHandle = new Label("▼");
        autoFillHandle.setStyle(
                "-fx-background-color: #9d4edd;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 9px;" +
                        "-fx-padding: 2px 4px;" +
                        "-fx-background-radius: 10px;"
        );
        autoFillHandle.setCursor(Cursor.CROSSHAIR);
        autoFillHandle.setMouseTransparent(false);

        overlayPane.getChildren().add(autoFillHandle);

        sourceTextField = tf;
        sourceRow = row;
        sourceCol = col;

        updateAutoFillHandlePosition();

        autoFillHandle.setOnMousePressed(e -> {
            clearHighlight();
            isAutoFillDragging = true;
            e.consume();
        });
        autoFillHandle.setOnMouseDragged(e -> {
            handleAutoFillDrag(e);
            e.consume();
        });
        autoFillHandle.setOnMouseReleased(e -> {
            handleAutoFillRelease(e);
            isAutoFillDragging = false;
            e.consume();
        });
    }

    private void handleAutoFillDrag(MouseEvent e) {
        clearHighlight();

        double sceneX = e.getSceneX();
        double sceneY = e.getSceneY();

        int[] target = getCellFromScene(sceneX, sceneY);
        if (target == null || sourceRow < 0 || sourceCol < 0) return;

        int targetRow = target[0];
        int targetCol = target[1];

        Grid gridModel = GridController.getGridController().getGrid();
        targetCol = Math.max(0, Math.min(targetCol, gridModel.getCol() - 1));
        targetRow = Math.max(0, Math.min(targetRow, gridModel.getRow() - 1));

        int startRow = Math.min(sourceRow, targetRow);
        int endRow = Math.max(sourceRow, targetRow);
        int startCol = Math.min(sourceCol, targetCol);
        int endCol = Math.max(sourceCol, targetCol);

        for (int r = startRow; r <= endRow; r++) {
            for (int c = startCol; c <= endCol; c++) {

                if (r == sourceRow && c == sourceCol) continue;

                Node node = getNodeFromGridPane(excelGrid, c + 1, r + 1);
                if (node instanceof TextField targetTf) {
                    targetTf.setStyle(getHighlightStyle());
                    highlightedCells.add(targetTf);
                }
            }
        }
    }

    private void handleAutoFillRelease(MouseEvent e) {
        int[] target = getCellFromScene(e.getSceneX(), e.getSceneY());
        if (target != null && sourceRow >= 0 && sourceCol >= 0) {
            int trgRow = target[0];
            int trgCol = target[1];

            int startR = Math.min(sourceRow, trgRow);
            int endR = Math.max(sourceRow, trgRow);
            int startC = Math.min(sourceCol, trgCol);
            int endC = Math.max(sourceCol, trgCol);

            String sourceName = toCellName(sourceRow, sourceCol);
            String startTarget = toCellName(startR, startC);
            String endTarget = toCellName(endR, endC);

            FormulaEvaluator.getFormulaEvaluator().autoFill(sourceName, startTarget, endTarget);


            Grid gridModel = GridController.getGridController().getGrid();
            for (int r = startR; r <= endR; r++) {
                for (int c = startC; c <= endC; c++) {
                    Cell cell = gridModel.getGrid()[r][c];
                    Node node = getNodeFromGridPane(excelGrid, c + 1, r + 1);
                    if (node instanceof TextField targetTf) {
                        if (cell.getRawContent() != null && !cell.getRawContent().isEmpty()) {
                            try {
                                if (!isString(cell.getRawContent())) {
                                    double res = FormulaEvaluator.getFormulaEvaluator().evaluate(cell.getRawContent(), cell);
                                    targetTf.setText(String.valueOf(res));
                                    cell.setComputedValue(res);
                                } else {
                                    targetTf.setText(cell.getRawContent());
                                }
                            } catch (Exception ex) {
                                targetTf.setText(cell.getRawContent());
                            }
                        } else {
                            targetTf.setText("");
                        }
                        cell.setTextField(targetTf);
                    }
                }
            }

            if (sourceTextField != null) {
                Cell sourceCell = gridModel.getGrid()[sourceRow][sourceCol];
                handleCellCommit(sourceTextField, sourceCell);
            }
        }

        clearHighlight();
        sourceRow = -1;
        sourceCol = -1;
        sourceTextField = null;
    }

    private void removeAutoFillHandle() {
        if (autoFillHandle != null && autoFillHandle.getParent() != null) {
            Pane parent = (Pane) autoFillHandle.getParent();
            parent.getChildren().remove(autoFillHandle);
            autoFillHandle = null;
            sourceTextField = null;
        }
    }

    private void clearHighlight() {
        for (TextField tf : highlightedCells) {
            if (!tf.isFocused()) {
                applyNormalStyle(tf);
            } else {
                tf.setStyle(getFocusedStyle());
            }
        }
        highlightedCells.clear();
    }

    private void handleCellCommit(TextField tf, Cell cell) {
        String raw = tf.getText();
        Object ud = tf.getUserData();
        String previousText = "";

        if (ud instanceof CellInfo info) {
            previousText = info.text();
        }

        if (raw == null || raw.trim().isEmpty()) {
            tf.setText(previousText != null ? previousText : "");
            if (previousText != null && !previousText.isEmpty()) {
                cell.setRawContent(previousText);
            }
            return;
        }

        if (raw.equals(previousText)) {
            return;
        }

        cell.setRawContent(raw);
        try {
            if (!isString(raw)) {
                double result = FormulaEvaluator.getFormulaEvaluator().evaluate(raw, cell);
                tf.setText(String.valueOf(result));
                cell.setComputedValue(result);
                FormulaEvaluator.getFormulaEvaluator().updateDependents(cell);
            } else {
                cell.setType(CellType.STRING);
                tf.setText(raw);
            }

            Integer rowIdx = GridPane.getRowIndex(tf);
            Integer colIdx = GridPane.getColumnIndex(tf);
            if (rowIdx != null && colIdx != null) {
                tf.setUserData(new CellInfo(rowIdx - 1, colIdx - 1, raw));
            }
        } catch (Exception ex) {
            tf.setText("ERROR");
        }
    }

    private TextField createModernTextField() {
        TextField textField = new TextField();
        textField.setAlignment(Pos.CENTER);
        applyNormalStyle(textField);

        InnerShadow innerShadow = new InnerShadow();
        innerShadow.setColor(Color.rgb(0, 0, 0, 0.4));
        innerShadow.setOffsetX(2);
        innerShadow.setOffsetY(2);
        innerShadow.setRadius(4);
        textField.setEffect(innerShadow);

        return textField;
    }

    private Label createColumnHeader(String text) {
        Label label = new Label(text);
        label.setPrefWidth(90);
        label.setPrefHeight(40);
        label.setAlignment(Pos.CENTER);
        label.setStyle("-fx-background-color: linear-gradient(to bottom, #7209b7, #560bad, #480ca8);" +
                "-fx-text-fill: linear-gradient(to bottom, #ffffff, #e0e0e0);" +
                "-fx-font-weight: 900;" +
                "-fx-font-size: 16px;" +
                "-fx-padding: 8 12;" +
                "-fx-border-color: linear-gradient(to bottom, #b5179e, #f72585);" +
                "-fx-border-width: 2;" +
                "-fx-background-radius: 12 12 6 6;" +
                "-fx-border-radius: 12 12 6 6;");
        return label;
    }

    private Label createRowHeader(String text) {
        Label label = new Label(text);
        label.setPrefWidth(50);
        label.setPrefHeight(35);
        label.setAlignment(Pos.CENTER);
        label.setStyle("-fx-background-color: linear-gradient(to right, #7209b7, #560bad, #480ca8);" +
                "-fx-text-fill: linear-gradient(to right, #ffffff, #e0e0e0);" +
                "-fx-font-weight: 900;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 8 6;" +
                "-fx-border-color: linear-gradient(to right, #b5179e, #f72585);" +
                "-fx-border-width: 2;" +
                "-fx-background-radius: 6 12 12 6;" +
                "-fx-border-radius: 6 12 12 6;");
        return label;
    }

    private void applyNormalStyle(TextField textField) {
        textField.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #f8f9fa);" +
                "-fx-border-color: linear-gradient(to bottom, #dee2e6, #adb5bd);" +
                "-fx-border-width: 2;" +
                "-fx-text-fill: #2b2d42;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-padding: 8 10;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;");
        textField.setEffect(null);
    }

    private void applyFocusStyle(TextField textField, DropShadow glow, Glow neonGlow) {
        textField.setStyle(getFocusedStyle());
        textField.setEffect(glow);
    }

    private String getFocusedStyle() {
        return "-fx-background-color: linear-gradient(to bottom, #ffffff, #e9ecef);" +
                "-fx-border-color: linear-gradient(to bottom, #4cc9f0, #4361ee);" +
                "-fx-border-width: 3;" +
                "-fx-text-fill: #000000;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 16px;" +
                "-fx-padding: 8 10;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;";
    }

    private String getHoverStyle() {
        return "-fx-background-color: linear-gradient(to bottom, #f8f9fa, #e9ecef);" +
                "-fx-border-color: linear-gradient(to bottom, #4cc9f0, #4361ee);" +
                "-fx-border-width: 2;" +
                "-fx-text-fill: #2b2d42;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-padding: 8 10;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;";
    }

    private String getHighlightStyle() {
        return "-fx-background-color: linear-gradient(to bottom, #ffffff, #f8f9fa);" +
                "-fx-border-color: #9d4edd;" +
                "-fx-border-width: 3;" +
                "-fx-border-style: dashed;" +
                "-fx-text-fill: #2b2d42;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-padding: 8 10;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;" +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 6, 0, 0, 2);";
    }

    private Node getNodeFromGridPane(GridPane gridPane, int col, int row) {
        for (Node node : gridPane.getChildren()) {
            Integer columnIndex = GridPane.getColumnIndex(node);
            Integer rowIndex = GridPane.getRowIndex(node);
            if (columnIndex == null) columnIndex = 0;
            if (rowIndex == null) rowIndex = 0;
            if (columnIndex == col && rowIndex == row) return node;
        }
        return null;
    }

    private int[] getCellFromScene(double sceneX, double sceneY) {
        for (Node node : excelGrid.getChildren()) {
            if (!(node instanceof TextField tf)) continue;

            var bounds = tf.localToScene(tf.getBoundsInLocal());
            if (bounds.contains(sceneX, sceneY)) {
                Integer colIdx = GridPane.getColumnIndex(tf);
                Integer rowIdx = GridPane.getRowIndex(tf);
                if (colIdx == null) colIdx = 0;
                if (rowIdx == null) rowIdx = 0;
                if (colIdx > 0 && rowIdx > 0) {
                    int modelCol = colIdx - 1;
                    int modelRow = rowIdx - 1;
                    return new int[]{ modelRow, modelCol };
                } else {
                    return null;
                }
            }
        }
        return null;
    }

    private boolean isString(String str) {
        return str != null && str.startsWith("\"") && str.endsWith("\"");
    }

    private String toCellName(int row, int col) {
        char colChar = (char) ('A' + col);
        return colChar + String.valueOf(row + 1);

    }

    private record CellInfo(int row, int col, String text) {}



}
