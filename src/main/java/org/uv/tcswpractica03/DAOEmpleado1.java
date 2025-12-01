/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica03;

import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author christopher
 */
public class DAOEmpleado1 {

    DAOEmpleado dao = new DAOEmpleado();

    public boolean agregarEmpleado() {
        String nombre = JOptionPane.showInputDialog("Nombre del empleado:");
        String direccion = JOptionPane.showInputDialog("Dirección:");
        String telefono = JOptionPane.showInputDialog("Teléfono:");

        Empleados emp = new Empleados();
        emp.setNombre(nombre);
        emp.setDireccion(direccion);
        emp.setTelefono(telefono);

        if (dao.guardar(emp)) {
            JOptionPane.showMessageDialog(null, "Empleado agregado ");
        } else {
            JOptionPane.showMessageDialog(null, "Error al agregar empleado.");
        }
        return false;
    }

    public boolean eliminarEmpleado() {
        Long id = Long.valueOf(JOptionPane.showInputDialog("ID del empleado:"));
        Empleados eliminado = dao.eliminar(id);
        if (eliminado != null) {
            JOptionPane.showMessageDialog(null, "Empleado eliminado: " + eliminado.getNombre());
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró el empleado con ID " + id);
        }
        return false;
    }

    public boolean modificarEmpleado() {
        Long id = Long.valueOf(JOptionPane.showInputDialog("ID del empleado::"));
        String nombre = JOptionPane.showInputDialog("Nuevo nombre:");
        String direccion = JOptionPane.showInputDialog("Nueva dirección:");
        String telefono = JOptionPane.showInputDialog("Nuevo teléfono:");

        Empleados empNuevo = new Empleados();
        empNuevo.setNombre(nombre);
        empNuevo.setDireccion(direccion);
        empNuevo.setTelefono(telefono);

        Empleados modificado = dao.modificar(empNuevo, id);
        if (modificado != null) {
            JOptionPane.showMessageDialog(null, "Empleado modificado correctamente.");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo modificar el empleado.");
        }
        return false;
    }

    public boolean buscarEmpleado() {
        Long id = Long.valueOf(JOptionPane.showInputDialog("ID del empleado:"));
        Empleados emp = dao.findByID(id);
        if (emp != null) {
            JOptionPane.showMessageDialog(null,
                    "Empleado encontrado:\n"
                    + "ID: " + emp.getClave() + "\n"
                    + "Nombre: " + emp.getNombre() + "\n"
                    + "Dirección: " + emp.getDireccion() + "\n"
                    + "Teléfono: " + emp.getTelefono());
        } else {
            JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
        }
        return false;
    }

    public boolean listarEmpleados() {
        List<Empleados> lista = dao.findAll();
        if (lista != null && !lista.isEmpty()) {
            StringBuilder sb = new StringBuilder(" EMPLEADOS \n");
            for (Empleados e : lista) {
                sb.append("ID: ").append(e.getClave())
                        .append(" | Nombre: ").append(e.getNombre())
                        .append(" | Dirección: ").append(e.getDireccion())
                        .append(" | Teléfono: ").append(e.getTelefono())
                        .append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        } else {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados.");
        }
        return false;
    }
}
