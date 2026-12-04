/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

/**
 *
 * @author User
 */
public class ControladorTela {

    @FXML
    BorderPane borderPane;

    Parent telaCardapio;

    @FXML
    public void abrirTelaCardapio() throws IOException {
        if (telaCardapio == null) {
            telaCardapio = FXMLLoader.load(getClass().getResource("/visao/TelaCardapio.fxml"));
        }
        borderPane.setCenter(telaCardapio);
    }

}
