package com.cgvsu.rasterizationfxapp;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import com.cgvsu.rasterization.Rasterization;
import javafx.scene.paint.Color;

public class RasterizationController {

    @FXML
    AnchorPane anchorPane;

    @FXML
    Canvas canvas;

    @FXML
    void initialize() {
        anchorPane.prefWidthProperty().addListener((obs, oldVal, newVal) -> {
            canvas.setWidth(newVal.doubleValue());
            drawLines();
        });

        anchorPane.prefHeightProperty().addListener((obs, oldVal, newVal) -> {
            canvas.setHeight(newVal.doubleValue());
            drawLines();
        });

        drawLines();
    }

    void drawLines() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        Rasterization.drawLine(gc, 100, 100, 500, 500, Color.RED, Color.BLUE);
        Rasterization.drawLine(gc, 100, 500, 500, 100, Color.GREEN, Color.RED);
        Rasterization.drawLine(gc, 100, 300, 500, 300, Color.GREEN, Color.RED);
    }
}