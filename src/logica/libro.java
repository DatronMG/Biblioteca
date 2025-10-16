
package logica;

import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idLibro; 
    
    private String titulo; 
    private String autor; 
    private String genero; 
    
    @OneToMany(mappedBy = "libros", cascade = CascadeType.ALL)
    private List<arquiler> arquileres; 

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public List<arquiler> getArquileres() {
        return arquileres;
    }

    public void setArquileres(List<arquiler> arquileres) {
        this.arquileres = arquileres;
    }



    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
