package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.shape.Circle;

public class HelloController {
    @FXML
    private Circle circulo;

    @FXML
    protected void mostrarCirculo() {
        circulo.setVisible(true);
    }
    @FXML
    protected void nomostrarCirculo() {
        circulo.setVisible(false);
    }


}
