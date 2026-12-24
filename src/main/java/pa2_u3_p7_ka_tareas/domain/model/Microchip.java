package pa2_u3_p7_ka_tareas.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "microchips")
public class Microchip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "micro_id")
    private Integer id;

    @Column(name = "micro_codigo")
    private String codigo;

    @Column(name = "micro_fechaImplante")
    private LocalDateTime fechaImplante;

    @OneToOne(cascade = {CascadeType.PERSIST}, fetch = FetchType.LAZY)
    @JoinColumn(name = "micro_id_mascota")
    private Mascota mascota;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public LocalDateTime getFechaImplante() {
        return fechaImplante;
    }
    public void setFechaImplante(LocalDateTime fechaImplante) {
        this.fechaImplante = fechaImplante;
    }
    public void setMascota(Microchip mi) {
    }
    
    @Override
    public String toString() {
        return "Microchip [id=" + id + ", codigo=" + codigo + ", fechaImplante=" + fechaImplante + ", mascota="
                + mascota + "]";
    }
    

}
