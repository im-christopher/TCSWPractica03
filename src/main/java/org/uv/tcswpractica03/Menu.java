/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica03;

import javax.swing.JOptionPane;
    
/**
 *
 * @author christopher
 */
public class Menu {

    DAOEmpleado1 input = new DAOEmpleado1();

    public int mostrarMenu() {
        try {
            return Integer.parseInt(JOptionPane.showInputDialog(
                    "Hibernate Empleados\n"
                    + "1. Agregar\n"
                    + "2. Eliminar\n"
                    + "3. Modificar\n"
                    + "4. Buscar\n"
                    + "5. Lista de empleados\n"
                    + "6. Salir\n\n"
                    + "Selecciona una opción:"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un número válido.");
            return 0;
        }
    }

    public void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                input.agregarEmpleado();
                break;
            case 2:
                input.eliminarEmpleado();
                break;
            case 3:
                input.modificarEmpleado();
                break;

            case 4:
                input.buscarEmpleado();
                break;

            case 5:
                input.listarEmpleados();
                break;

            case 6:
                JOptionPane.showMessageDialog(null, "ADIOOOS HIBERNATEEEE");
                break;

            default:
                JOptionPane.showMessageDialog(null, "Opción inválida.");
        }
    }
}
