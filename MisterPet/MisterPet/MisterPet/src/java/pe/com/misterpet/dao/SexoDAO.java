/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Sexo;
/**
 *
 * @author enriq
 */
public interface SexoDAO {
    List<Sexo> findAll();
    List<Sexo> findAllCustom();
    Sexo findById(int codigo);
    boolean add(Sexo obj);
    boolean update(Sexo obj);
    boolean delete(Sexo obj);
    boolean enable(Sexo obj);
    boolean disable(Sexo obj);
}
