/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Proveedor;

/**
 *
 * @author PC
 */
public interface ProveedorDAO {

    List<Proveedor> findAll();

    List<Proveedor> findAllCustom();

    Proveedor findById(int codigo);

    boolean add(Proveedor obj);

    boolean update(Proveedor obj);

    boolean delete(Proveedor obj);

    boolean enable(Proveedor obj);

    boolean disable(Proveedor obj);

}
