package dam.accesodatos.modelo.entidades;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "sede")
public class Sede implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sede")
    private Integer idSede;
    @Column(name = "nom_sede", length = 20, nullable = false)
    private String nomSede;

    public Sede() {
    }

    public Sede(String nomSede) {
        this.nomSede = nomSede;
    }

    public Integer getIdSede() {
        return idSede;
    }

    public void setIdSede(Integer idSede) {
        this.idSede = idSede;
    }

    public String getNomSede() {
        return nomSede;
    }

    public void setNomSede(String nomSede) {
        this.nomSede = nomSede;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Sede)) {
            return false;
        }
        Sede otra = (Sede) o;
        return idSede != null && idSede.equals(otra.idSede);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Sede{id=" + idSede + ", nombre=" + nomSede + "}";
    }
}

