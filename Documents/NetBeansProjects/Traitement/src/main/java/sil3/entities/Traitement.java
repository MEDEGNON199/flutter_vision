/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sil3.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

/**
 *
 * @author user
 */
@Entity
@Table(name = "traitement")
@NamedQueries({
    @NamedQuery(name = "Traitement.findAll", query = "SELECT t FROM Traitement t"),
    @NamedQuery(name = "Traitement.findById", query = "SELECT t FROM Traitement t WHERE t.id = :id"),
    @NamedQuery(name = "Traitement.findByMedicament", query = "SELECT t FROM Traitement t WHERE t.medicament = :medicament"),
    @NamedQuery(name = "Traitement.findByDose", query = "SELECT t FROM Traitement t WHERE t.dose = :dose"),
    @NamedQuery(name = "Traitement.findByDuree", query = "SELECT t FROM Traitement t WHERE t.duree = :duree")})
public class Traitement implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 50)
    @Column(name = "medicament")
    private String medicament;
    @Size(max = 50)
    @Column(name = "dose")
    private String dose;
    @Size(max = 50)
    @Column(name = "duree")
    private String duree;
    @JoinColumn(name = "consultation_id", referencedColumnName = "id")
    @ManyToOne
    private Consultation consultationId;

    public Traitement() {
    }

    public Traitement(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMedicament() {
        return medicament;
    }

    public void setMedicament(String medicament) {
        this.medicament = medicament;
    }

    public String getDose() {
        return dose;
    }

    public void setDose(String dose) {
        this.dose = dose;
    }

    public String getDuree() {
        return duree;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public Consultation getConsultationId() {
        return consultationId;
    }

    public void setConsultationId(Consultation consultationId) {
        this.consultationId = consultationId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Traitement)) {
            return false;
        }
        Traitement other = (Traitement) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sil3.traitement.Traitement[ id=" + id + " ]";
    }
    
}
