/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.com.misterpet.dao;

import java.util.List;
import pe.com.misterpet.model.TipoDocumento;
/**
 *
 * @author enriq
 */
public interface TipoDocumentoDAO {
    List<TipoDocumento> findAll();
    List<TipoDocumento> findAllCustom();
    TipoDocumento findById(int codigo);
    boolean add(TipoDocumento obj);
    boolean update(TipoDocumento obj);
    boolean delete(TipoDocumento obj);
    boolean enable(TipoDocumento obj);
    boolean disable(TipoDocumento obj);
}
