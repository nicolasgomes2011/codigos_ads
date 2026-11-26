/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.Dimension;
import javax.swing.JDesktopPane;
import visao.TelaCardapio;

/**
 *
 * @author User
 */
public class ControladorTela {

    JDesktopPane desktopPane;
    TelaCardapio telaCardapio = new TelaCardapio();

    public ControladorTela(JDesktopPane desktopPane) {
        this.desktopPane = desktopPane;
    }

public void abrirTelaCardapio(){
   desktopPane.removeAll();
   desktopPane.updateUI();
   Dimension resolucao = desktopPane.getSize();
   telaCardapio.setSize(resolucao);
   telaCardapio.setLocation(0, 0);
   desktopPane.add(telaCardapio);
   telaCardapio.setVisible(true);
}


}
