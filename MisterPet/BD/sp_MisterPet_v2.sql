USE MisterPet_BD;

-- ===============================
-- PROCEDIMIENTO: sp_ValidarUsuario
-- ===============================
DELIMITER $$

DROP PROCEDURE IF EXISTS sp_ValidarUsuario$$
CREATE PROCEDURE sp_ValidarUsuario(
    IN _usuario VARCHAR(40),
    IN _clave   VARCHAR(40)
)
BEGIN
    SELECT 
        e.codemp,
        e.nomemp,
        e.apepemp,
        e.apememp, 
        e.usuemp,
        r.codrol,
        r.nomrol,
        e.estemp 
    FROM empleado e
    INNER JOIN rol r 
        ON e.codrol = r.codrol
    WHERE e.usuemp = _usuario 
      AND e.claemp = _clave 
      AND e.estemp = 1;
END$$

DELIMITER ;

-- ==========================================
-- PROCEDIMIENTO: sp_MostrarRegistroCompra
-- ==========================================
DELIMITER $$

DROP PROCEDURE IF EXISTS sp_MostrarRegistroCompra$$
CREATE PROCEDURE sp_MostrarRegistroCompra()
BEGIN
    SELECT 
        rc.nrocom,
        rc.feccom,
        pv.nomprov,
        pv.repprov,
        e.nomemp,
        e.apepemp,
        e.apememp,
        rc.estcom,
        IFNULL(SUM(dr.precom * dr.cancom), 0) AS totalcompra
    FROM registrocompra rc
    LEFT JOIN proveedor pv 
        ON rc.codprov = pv.codprov
    LEFT JOIN empleado e 
        ON rc.codemp = e.codemp
    LEFT JOIN detalleregistrocompra dr 
        ON rc.nrocom = dr.nrocom
    GROUP BY 
        rc.nrocom,
        rc.feccom,
        pv.nomprov,
        pv.repprov,
        e.nomemp,
        e.apepemp,
        e.apememp,
        rc.estcom
    ORDER BY rc.nrocom ASC;
END$$

DELIMITER ;



-- ===============================
-- PRUEBAS
-- ===============================
CALL sp_ValidarUsuario('marial','clave456');


