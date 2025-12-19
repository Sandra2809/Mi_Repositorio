/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Rol;

/**
 *
 * @author PC
 */
public interface RolDAO {

    List<Rol> findAll();

    List<Rol> findAllCustom();

    Rol findById(int codigo);

    boolean add(Rol r);

    boolean update(Rol r);
    
    boolean delete(Rol r);
    
    boolean disable(Rol r);

    boolean enable(Rol r);
    
}
