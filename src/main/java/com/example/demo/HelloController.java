package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public class HelloController {
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle rectangulo;
    @FXML
    private Polygon triangulo;

    @FXML
    protected void mostrarCirculo() {
        circulo.setVisible(true);
    }
    @FXML
    protected void nomostrarCirculo() {
        circulo.setVisible(false);
    }
    @FXML
    protected void mostrarRectangulo(){
        rectangulo.setVisible(true);
    }
    @FXML
    protected void nomostrarRectangulo() {
        rectangulo.setVisible(false);
    }
    @FXML
    protected void mostrarTriangulo() {
        triangulo.setVisible(true);
    }
    @FXML
    protected void nomostrarTriangulo() {
        triangulo.setVisible(false);
    }
}
