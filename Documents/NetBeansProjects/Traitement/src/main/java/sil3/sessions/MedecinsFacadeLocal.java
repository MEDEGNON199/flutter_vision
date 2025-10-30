/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package sil3.sessions;

import jakarta.ejb.Local;
import java.util.List;
import sil3.entities.Medecins;

/**
 *
 * @author user
 */
@Local
public interface MedecinsFacadeLocal {

    void create(Medecins medecins);

    void edit(Medecins medecins);

    void remove(Medecins medecins);

    Medecins find(Object id);

    List<Medecins> findAll();

    List<Medecins> findRange(int[] range);

    int count();
    
}
