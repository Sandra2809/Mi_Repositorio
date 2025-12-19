/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Marca;

/**
 *
 * @author enriq
 */
public interface MarcaDAO {
    List<Marca> findAll();
    List<Marca> findAllCustom();
    Marca findById(int codigo);
    boolean add(Marca obj);
    boolean update(Marca obj);
    boolean delete(Marca obj);
    boolean enable(Marca obj);
    boolean disable(Marca obj);
}
