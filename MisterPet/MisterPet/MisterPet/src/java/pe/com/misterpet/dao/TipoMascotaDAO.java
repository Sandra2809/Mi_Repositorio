/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.TipoMascota;


public interface TipoMascotaDAO {
    List<TipoMascota> findAll();
    List<TipoMascota> findAllCustom();
    TipoMascota findById(int codigo);
    boolean add(TipoMascota obj);
    boolean update(TipoMascota obj);
    boolean delete(TipoMascota obj);
    boolean enable(TipoMascota obj);
    boolean disable(TipoMascota obj);
}
