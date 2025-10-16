
package clases;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import logica.libro;
import controladores.libroJpaController; 
import java.util.List;

public class libross {
    
    private interfaz inter;

    public libross(interfaz inter) {
        this.inter = inter;
    }
    libroJpaController control = new libroJpaController();

    public void insertar() { //clase para insertar
        try {
            String texto = inter.autorLibro.getText();
            String texto2 = inter.generoLibro.getText();
            String texto3 = inter.tituloLibro.getText();

            inter.autorLibro.setText("");
            inter.generoLibro.setText("");
            inter.tituloLibro.setText("");

            libro libros = new libro();
            libros.setAutor(texto);
            libros.setGenero(texto2);
            libros.setTitulo(texto3);
            control.Crear(libros);

            JOptionPane.showMessageDialog(null, "INSERTADO CORRECTAMENTE");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR" + e.getMessage());
        }
    }

    public void editar(Integer id) { //clase para editar
        try {
            libro libros = control.findLibro(id);
            if (libros != null) {
                String texto = inter.autorLibro.getText();
                String texto2 = inter.tituloLibro.getText();
                String texto3 = inter.generoLibro.getText();
                libros.setAutor(texto);
                libros.setTitulo(texto2);
                libros.setGenero(texto3);

                control.Actualizar(libros);

                inter.autorLibro.setText("");
                inter.tituloLibro.setText("");
                inter.generoLibro.setText("");

                JOptionPane.showMessageDialog(null, "ACTUALIZADO");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontrO el juego seleccionado");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR" + e.getMessage());
        }
    }

    public void eliminar(Integer id) { //clase para eliminar
        try {
            control.eliminar(id);
            JOptionPane.showMessageDialog(null, "ELIMINADO");
            inter.autorLibro.setText("");
            inter.generoLibro.setText("");
            inter.tituloLibro.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR" + e.getMessage());
        }
    }

    public void cargarTabla() { //clase para la tabla
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Autor");
        modelo.addColumn("Titulo");
        modelo.addColumn("Genero");

        for (libro j : control.listar()) {
            Object[] fila = new Object[4];
            fila[0] = j.getIdLibro();
            fila[1] = j.getAutor();
            fila[2] = j.getTitulo();
            fila[3] = j.getGenero();
            modelo.addRow(fila);
        }
        inter.setTablaModel(modelo);
    }

    public void buscarYMostrarTabla(String titulo) {
        String textoBuscar = inter.buscar.getText().trim();

        if (textoBuscar.isEmpty()) {
            return; 
        }
        List<libro> resultados = control.buscarPorTitulo(textoBuscar);

        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontraron libros");
        } else {

            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("ID");
            modelo.addColumn("Autor");
            modelo.addColumn("Titulo");
            modelo.addColumn("Genero");

            for (libro j : resultados) {
                Object[] fila = new Object[4];
                fila[0] = j.getIdLibro();
                fila[1] = j.getAutor();
                fila[2] = j.getTitulo();
                fila[3] = j.getGenero();
                modelo.addRow(fila);
            }

            inter.tabla.setModel(modelo);
        }
    }
}
