/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.Distrito;

/**
 *
 * @author PC
 */
public interface DistritoDAO {

    List<Distrito> findAll();

    List<Distrito> findAllCustom();

    Distrito findById(int codigo);

    boolean add(Distrito obj);

    boolean update(Distrito obj);

    boolean delete(Distrito obj);

    boolean enable(Distrito obj);

    boolean disable(Distrito obj);

}
