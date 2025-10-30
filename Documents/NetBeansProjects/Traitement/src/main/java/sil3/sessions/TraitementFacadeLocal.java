/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package sil3.sessions;

import jakarta.ejb.Local;
import java.util.List;
import sil3.entities.Traitement;

/**
 *
 * @author user
 */
@Local
public interface TraitementFacadeLocal {

    void create(Traitement traitement);

    void edit(Traitement traitement);

    void remove(Traitement traitement);

    Traitement find(Object id);

    List<Traitement> findAll();

    List<Traitement> findRange(int[] range);

    int count();
    
}
