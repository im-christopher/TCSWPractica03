package org.uv.tcswpractica03;

import java.util.List;
import javax.swing.JOptionPane;
import org.hibernate.Session;
import org.hibernate.Transaction;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/**
 *
 * @author christopher
 */
public class TCSWPractica03 {

    public static void main(String[] args) {
        Menu menu = new Menu();
        int opcion = 0;
        do {
            opcion = menu.mostrarMenu();
            menu.ejecutarOpcion(opcion);
        } while (opcion != 6);
    }
}
