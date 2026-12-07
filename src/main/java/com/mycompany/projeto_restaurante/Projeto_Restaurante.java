/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.projeto_restaurante;

import javax.swing.SwingUtilities;
import View.ViewLogin;

/**
 *
 * @author Artur
 */
public class Projeto_Restaurante {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ViewLogin tela = new ViewLogin();
            tela.setVisible(true);
        });
    }
}
