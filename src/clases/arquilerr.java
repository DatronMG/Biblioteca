package clases;

import controladores.arquilerJpaController;
import controladores.clienteJpaController;
import controladores.libroJpaController;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import logica.arquiler;
import logica.cliente;
import logica.libro;

public class arquilerr {

    private interfaz inter;
    private arquilerJpaController arquiControl = new arquilerJpaController();
    private clienteJpaController clienteControl = new clienteJpaController();
    private libroJpaController libroControl = new libroJpaController();

    public arquilerr(interfaz inter) {
        this.inter = inter;
    }

    public void insertar() { //clase para insertar
        try {
            Date fechaInicioDate = inter.fechaArquilado.getDate();
            Date fechaEntregaDate = inter.fechaEntregado.getDate();
            if (fechaInicioDate == null || fechaEntregaDate == null) {
                JOptionPane.showMessageDialog(null, "Debes seleccionar ambas fechas.");
                return;
            }

            LocalDate fechaArquilado = fechaInicioDate.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            LocalDate fechaEntrega = fechaEntregaDate.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            String idCliente = inter.idClienteArquiler.getText();
            String idLibro = inter.idLibroArquiler.getText();
            String estado = (String) inter.estadoArquiler.getSelectedItem();

            if (idCliente.isEmpty() || idLibro.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar los IDs de cliente y libro");
                return;
            }

            int idClientee = Integer.parseInt(idCliente);
            int idLibroo = Integer.parseInt(idLibro);

            cliente cli = clienteControl.buscarPorId(idClientee);
            libro lib = libroControl.buscarPorId(idLibroo);

            if (cli == null) {
                JOptionPane.showMessageDialog(null, "El cliente con ID " + idClientee + " no existe");
                return;
            }

            if (lib == null) {
                JOptionPane.showMessageDialog(null, "El libro con ID " + idLibroo + " no existe");
                return;
            }

            arquiler nuevoArquiler = new arquiler();
            nuevoArquiler.setFechaArquilado(fechaArquilado);
            nuevoArquiler.setFechaEntrega(fechaEntrega);
            nuevoArquiler.setEstado(estado);
            nuevoArquiler.setClientes(cli);
            nuevoArquiler.setLibros(lib);

            arquiControl.Crear(nuevoArquiler);
            JOptionPane.showMessageDialog(null, "INSERTADO CORRECTAMENTE");

            inter.idClienteArquiler.setText("");
            inter.idLibroArquiler.setText("");
            inter.fechaArquilado.setDate(null);
            inter.fechaEntregado.setDate(null);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Los IDs deben ser numeros validos.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al registrar alquiler: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void editar(Integer id) { //metodo para editar
        try {
            arquiler arq = arquiControl.findArquiler(id);
            if (arq != null) {

                Date fechaInicioDate = inter.fechaArquilado.getDate();
                Date fechaEntregaDate = inter.fechaEntregado.getDate();
                if (fechaInicioDate == null || fechaEntregaDate == null) {
                    JOptionPane.showMessageDialog(null, "Debes seleccionar ambas fechas");
                    return;
                }

                LocalDate fechaArquilado = fechaInicioDate.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();
                LocalDate fechaEntrega = fechaEntregaDate.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();

                int idCliente = Integer.parseInt(inter.idClienteArquiler.getText());
                int idLibro = Integer.parseInt(inter.idLibroArquiler.getText());
                String estado = (String) inter.estadoArquiler.getSelectedItem();

                cliente cli = clienteControl.buscarPorId(idCliente);
                libro lib = libroControl.buscarPorId(idLibro);

                if (cli == null || lib == null) {
                    JOptionPane.showMessageDialog(null, "Cliente o Libro no encontrado");
                    return;
                }

                arq.setFechaArquilado(fechaArquilado);
                arq.setFechaEntrega(fechaEntrega);
                arq.setEstado(estado);
                arq.setClientes(cli);
                arq.setLibros(lib);

                arquiControl.Actualizar(arq);
                JOptionPane.showMessageDialog(null, "ACTUALIZADO CORRECTAMENTE");
                limpiarCampos();

            } else {
                JOptionPane.showMessageDialog(null, "No se encontro el alquiler ");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al editar alquiler: " + e.getMessage());
        }
    }

    public void eliminar(Integer id) { //metodo para eliminar
        try {
            arquiControl.eliminar(id);
            JOptionPane.showMessageDialog(null, "ALQUILER ELIMINADO");
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }

    public void cargarTabla() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Alquiler");
        modelo.addColumn("ID Cliente");
        modelo.addColumn("Cliente");
        modelo.addColumn("ID Libro");
        modelo.addColumn("Libro");
        modelo.addColumn("Fecha Alquilado");
        modelo.addColumn("Fecha Entrega");
        modelo.addColumn("Estado");

        for (arquiler a : arquiControl.listar()) {
            Object[] fila = new Object[8];
            fila[0] = a.getIdArquiler();
            fila[1] = a.getClientes().getIdCliente();
            fila[2] = a.getClientes().getNombre();
            fila[3] = a.getLibros().getIdLibro();
            fila[4] = a.getLibros().getTitulo();
            fila[5] = a.getFechaArquilado();
            fila[6] = a.getFechaEntrega();
            fila[7] = a.getEstado();
            modelo.addRow(fila);
        }
        inter.tabla3.setModel(modelo);
    }

    private void limpiarCampos() {
        inter.idClienteArquiler.setText("");
        inter.idLibroArquiler.setText("");
        inter.fechaArquilado.setDate(null);
        inter.fechaEntregado.setDate(null);
    }

    public void buscarYMostrarTablaArquiler() {
        String textoBuscar = inter.buscar.getText().trim();

        List<arquiler> resultados = arquiControl.buscarPorNombreCliente(textoBuscar);

        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontraron coincidencias");
        } else {
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("ID Alquiler");
            modelo.addColumn("ID Cliente");
            modelo.addColumn("Cliente");
            modelo.addColumn("ID Libro");
            modelo.addColumn("Libro");
            modelo.addColumn("Fecha Alquilado");
            modelo.addColumn("Fecha Entrega");
            modelo.addColumn("Estado");

            for (arquiler a : resultados) {
                Object[] fila = new Object[8];
                fila[0] = a.getIdArquiler();
                fila[1] = a.getClientes().getIdCliente();
                fila[2] = a.getClientes().getNombre();
                fila[3] = a.getLibros().getIdLibro();
                fila[4] = a.getLibros().getTitulo();
                fila[5] = a.getFechaArquilado();
                fila[6] = a.getFechaEntrega();
                fila[7] = a.getEstado();
                modelo.addRow(fila);
            }
            inter.tabla3.setModel(modelo);
        }
    }
}

