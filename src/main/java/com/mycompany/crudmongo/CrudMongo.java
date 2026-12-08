/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.crudmongo;

import javax.swing.JFrame;

/**
 *
 * @author labesp
 */
public class CrudMongo {

    public static void main(String[] args) {
        JFrame ventana = new JFrame();
        ventana.add(new FrmClientes());
        ventana.setSize(600, 400);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}

