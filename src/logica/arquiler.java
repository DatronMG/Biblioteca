
package logica;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class arquiler implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idArquiler; 
    private LocalDate fechaArquilado; 
    private LocalDate fechaEntrega; 
    private String estado; 
    
    @ManyToOne
    @JoinColumn(name = "idCliente")
    private cliente clientes;
    
    @ManyToOne
    @JoinColumn(name = "idLibro")
    private libro libros;

    public int getIdArquiler() {
        return idArquiler;
    }

    public void setIdArquiler(int idArquiler) {
        this.idArquiler = idArquiler;
    }

    public LocalDate getFechaArquilado() {
        return fechaArquilado;
    }

    public void setFechaArquilado(LocalDate fechaArquilado) {
        this.fechaArquilado = fechaArquilado;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public cliente getClientes() {
        return clientes;
    }

    public void setClientes(cliente clientes) {
        this.clientes = clientes;
    }

    public libro getLibros() {
        return libros;
    }

    public void setLibros(libro libros) {
        this.libros = libros;
    }
}
