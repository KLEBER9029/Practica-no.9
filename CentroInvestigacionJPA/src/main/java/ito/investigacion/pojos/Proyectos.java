package ito.investigacion.pojos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "proyectos", schema = "agro")
public class Proyectos implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proyecto", nullable = false)
    private Integer idProyecto;

    @Column(name = "nombre_proyecto", nullable = false, length = 150)
    private String nombreProyecto;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "rfc_director", referencedColumnName = "rfc")
    private Investigadores rfcDirector;

    @Column(name = "estado", length = 20)
    private String estado;

    public Proyectos() {
    }

    public Proyectos(String nombreProyecto, Investigadores rfcDirector, String estado) {
        this.nombreProyecto = nombreProyecto;
        this.rfcDirector = rfcDirector;
        this.estado = estado;
    }

    public Integer getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(Integer idProyecto) {
        this.idProyecto = idProyecto;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public Investigadores getRfcDirector() {
        return rfcDirector;
    }

    public void setRfcDirector(Investigadores rfcDirector) {
        this.rfcDirector = rfcDirector;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        String dir = (rfcDirector != null) ? rfcDirector.getRfc() : "null";
        return "Proyectos{" + "idProyecto=" + idProyecto + ", nombreProyecto=" + nombreProyecto + ", rfcDirector=" + dir + ", estado=" + estado + '}';
    }
}