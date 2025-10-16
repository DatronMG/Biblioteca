package clases;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import logica.cliente;
import controladores.clienteJpaController; 
import java.util.List;

public class clientee {
    
    private interfaz inter;

    public clientee(interfaz inter) {
        this.inter = inter;
    }
    clienteJpaController control = new clienteJpaController();

    public void insertar() { //clase para insertar
        try {
            String texto = inter.nombreCliente.getText();
            String texto2 = inter.direccionCliente.getText();
            String texto3 = inter.telefonoCliente.getText();
            int texto4 = Integer.parseInt(texto3); 

            inter.nombreCliente.setText("");
            inter.direccionCliente.setText("");
            inter.telefonoCliente.setText("");

            cliente clientes = new cliente();
            clientes.setNombre(texto);
            clientes.setDireccion(texto2);
            clientes.setTelefono(texto3);
            control.Crear(clientes);

            JOptionPane.showMessageDialog(null, "INSERTADO CORRECTAMENTE");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR" + e.getMessage());
        }
    }

    public void editar(Integer id) { //clase para editar
        try {
            cliente clientes = control.findCliente(id);
            if (clientes != null) {
                String texto = inter.nombreCliente.getText();
                String texto2 = inter.direccionCliente.getText();
                String texto3 = inter.telefonoCliente.getText();
                clientes.setNombre(texto);
                clientes.setDireccion(texto2);
                clientes.setTelefono(texto3);

                control.Actualizar(clientes);

                inter.nombreCliente.setText("");
                inter.direccionCliente.setText("");
                inter.telefonoCliente.setText("");

                JOptionPane.showMessageDialog(null, "ACTUALIZADO");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro el juego seleccionado");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR" + e.getMessage());
        }
    }

    public void eliminar(Integer id) { //calse para eliminar
        try {
            control.eliminar(id);
            JOptionPane.showMessageDialog(null, "ELIMINADO");
            inter.nombreCliente.setText("");
            inter.direccionCliente.setText("");
            inter.telefonoCliente.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR" + e.getMessage());
        }
    }

    public void cargarTabla() { //clase para la tabla
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Direccion");
        modelo.addColumn("Telefono");

        for (cliente j : control.listar()) {
            Object[] fila = new Object[4];
            fila[0] = j.getIdCliente();
            fila[1] = j.getNombre();
            fila[2] = j.getDireccion();
            fila[3] = j.getTelefono();
            modelo.addRow(fila);
        }
        inter.setTablaModel2(modelo);
    }
    
    public void buscarYMostrarTabla(String titulo) {
        String textoBuscar = inter.buscar.getText().trim();

        if (textoBuscar.isEmpty()) {
            return; 
        }
        List<cliente> resultados = control.buscarPorTitulo(textoBuscar);

        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontraron libros");
        } else {
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("ID");
            modelo.addColumn("Nombre");
            modelo.addColumn("Direccion");
            modelo.addColumn("Telefono");

            for (cliente j : resultados) {
                Object[] fila = new Object[4];
                fila[0] = j.getIdCliente();
                fila[1] = j.getNombre();
                fila[2] = j.getDireccion();
                fila[3] = j.getTelefono();
                modelo.addRow(fila);
            }
            inter.tabla2.setModel(modelo);
        }
    }
}
