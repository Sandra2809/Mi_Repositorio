-- ***************************************************************
-- SCRIPTS DE INSERCION DE DATOS PARA MISTER PET (MÓDULO COMPRAS)
-- ***************************************************************

-- 1. DESACTIVAR MODO SEGURO TEMPORALMENTE para permitir DELETE masivos
SET SQL_SAFE_UPDATES = 0;

-- SELECCION DE LA BASE DE DATOS (Usando el nombre correcto de la BD de Compras)
use MisterPet_BD;

-- INSERTANDO DATOS
-- ---------------------------------------------------
-- SIMPLES (Catálogos)
-- ---------------------------------------------------

-- categoria

delete from categoria;
insert into categoria(nomcat,estcat) values
('Alimentos Secos', 1);        -- codcat 1
insert into categoria(nomcat,estcat) values
('Accesorios Paseo', 1);      -- codcat 2
INSERT INTO categoria (nomcat, estcat) VALUES
('Higiene y Limpieza', 1),    -- codcat 3
('Juguetes', 1),              -- codcat 4
('Farmacia/Suplementos', 1),  -- codcat 5
('Camas y Ropa', 1);          -- codcat 6

-- marca
delete from marca;
insert into marca(nommar,estmar) values
('Royal Canin', 1);            -- codmar 1
insert into marca(nommar,estmar) values
('Eukanuba', 1);               -- codmar 2
insert into marca(nommar,estmar) values
('Pro Plan', 1);               -- codmar 3
insert into marca(nommar,estmar) values
('MisterPet Generica', 1);     -- codmar 4
INSERT INTO marca (nommar, estmar) VALUES
('Hill\'s Science Diet', 1),   -- codmar 5
('Kong', 1),                   -- codmar 6
('Fancy Feast', 1),            -- codmar 7
('Cat Chow', 1);               -- codmar 8

-- roles
delete from rol;
INSERT INTO rol (nomrol, estrol) VALUES
('Administrador', 1),
('Jefe de Compras', 1),
('Almacenero', 1),
('Contador', 1);

-- sexo
delete from sexo;
INSERT INTO sexo (nomsex, estsex) VALUES
('Masculino', 1),
('Femenino', 1);

-- tipo documento
delete from tipodocumento;
INSERT INTO tipodocumento (nomtipd, esttipd) VALUES
('DNI', 1),
('RUC', 1),
('Carnet Extranjería', 1);

-- distrito
delete from distrito;
insert into distrito(nomdis,estdis) values('Ancón',1);
insert into distrito(nomdis,estdis) values('Ate',1);
insert into distrito(nomdis,estdis) values('Barranco',1);
insert into distrito(nomdis,estdis) values('Breña',1);
insert into distrito(nomdis,estdis) values('Carabayllo',1);
insert into distrito(nomdis,estdis) values('Chaclacayo',1);
insert into distrito(nomdis,estdis) values('Chorrillos',1);
insert into distrito(nomdis,estdis) values('Cieneguilla',1);
insert into distrito(nomdis,estdis) values('Comas',1);
insert into distrito(nomdis,estdis) values('El Agustino',1);
insert into distrito(nomdis,estdis) values('Independencia',1);
insert into distrito(nomdis,estdis) values('Jesús María',1);
insert into distrito(nomdis,estdis) values('La Molina',1);
insert into distrito(nomdis,estdis) values('La Victoria',1);
insert into distrito(nomdis,estdis) values('Lima',1);
insert into distrito(nomdis,estdis) values('Lince',1);
insert into distrito(nomdis,estdis) values('Los Olivos',1);
insert into distrito(nomdis,estdis) values('Lurigancho',1);
insert into distrito(nomdis,estdis) values('Lurín',1);
insert into distrito(nomdis,estdis) values('Magdalena del Mar',1);
insert into distrito(nomdis,estdis) values('Miraflores',1);
insert into distrito(nomdis,estdis) values('Pachacámac',1);
insert into distrito(nomdis,estdis) values('Pucusana',1);
insert into distrito(nomdis,estdis) values('Pueblo Libre',1);
insert into distrito(nomdis,estdis) values('Puente Piedra',1);
insert into distrito(nomdis,estdis) values('Punta Hermosa',1);
insert into distrito(nomdis,estdis) values('Punta Negra',1);
insert into distrito(nomdis,estdis) values('Rímac',1);
insert into distrito(nomdis,estdis) values('San Bartolo',1);
insert into distrito(nomdis,estdis) values('San Borja',1);
insert into distrito(nomdis,estdis) values('San Isidro',1);
insert into distrito(nomdis,estdis) values('San Juan de Lurigancho',1);
insert into distrito(nomdis,estdis) values('San Juan de Miraflores',1);
insert into distrito(nomdis,estdis) values('San Luis',1);
insert into distrito(nomdis,estdis) values('San Martín de Porres',1);
insert into distrito(nomdis,estdis) values('San Miguel',1);
insert into distrito(nomdis,estdis) values('Santa Anita',1);
insert into distrito(nomdis,estdis) values('Santa María del Mar',1);
insert into distrito(nomdis,estdis) values('Santa Rosa',1);
insert into distrito(nomdis,estdis) values('Santiago de Surco',1);
insert into distrito(nomdis,estdis) values('Surquillo',1);
insert into distrito(nomdis,estdis) values('Villa El Salvador',1);
insert into distrito(nomdis,estdis) values('Villa María del Triunfo',1);
insert into distrito(nomdis,estdis) values('Callao',1);
insert into distrito(nomdis,estdis) values('Bellavista',1);
insert into distrito(nomdis,estdis) values('Carmen de La Legua-Reynoso',1);
insert into distrito(nomdis,estdis) values('La Perla',1);
insert into distrito(nomdis,estdis) values('La Punta',1);
insert into distrito(nomdis,estdis) values('Ventanilla',1);
insert into distrito(nomdis,estdis) values('Mi Perú',1);

-- tipomascota
delete from tipomascota;
insert into tipomascota(nomtipm, esttipm) values
('Perro', 1),      -- codtipm 1
('Gato', 1),       -- codtipm 2
('Ave', 1),        -- codtipm 3
('Roedor', 1);     -- codtipm 4

-- ---------------------------------------------------
-- CRUZADAS (Entidades y Productos)
-- ---------------------------------------------------
delete from producto;
-- Producto: (codmar, codcat, codtipm) -> (Marca, Categoría, Tipo Mascota)
-- ROYAL CANIN ADULTO PERRO MEDIANO - (1, 1, 1)
insert into producto(nompro,despro,prepro,canpro,fecing, estpro,codmar,codcat,codtipm) values
('Royal Canin Adulto Medium 15kg', 'Alimento completo para perros adultos de razas medianas, fortalece defensas.', 180.00, 50, now(), 1, 1, 1, 1); -- codpro 1

-- PRO PLAN KITTEN - (3, 1, 2)
insert into producto(nompro,despro,prepro,canpro,fecing, estpro,codmar,codcat,codtipm) values
('Pro Plan Kitten Pollo 3kg', 'Alimento seco para gatitos de 1 a 12 meses, alto en proteínas y DHA.', 65.00, 40, '2025-09-17', 1, 3, 1, 2); -- codpro 2

-- KONG JUGUETE PERRO - (6, 4, 1)
INSERT INTO producto (nompro, despro, prepro, canpro, fecing, estpro, codmar, codcat, codtipm) VALUES
('Juguete Kong Clásico Rojo Gde', 'Juguete dispensador de premios de caucho natural, ideal para perros grandes.', 45.00, 30, '2025-01-10', 1, 6, 4, 1), -- codpro 3
-- EUKANUBA ADULTO PERRO PEQUEÑO - (2, 1, 1)
('Eukanuba Adulto Small Breed 7.5kg', 'Fórmula para perros pequeños, promueve piel sana y pelaje brillante.', 120.00, 25, '2025-02-05', 1, 2, 1, 1), -- codpro 4
-- COLLAR PASEO - (4, 2, 1)
('Correa Retráctil 5m MisterPet', 'Correa de nylon retráctil, apta para perros de hasta 20kg.', 35.00, 60, '2025-03-01', 1, 4, 2, 1), -- codpro 5
-- CAT CHOW ADULTO - (8, 1, 2)
('Cat Chow Defense Plus Pescado 15kg', 'Alimento para gatos adultos con tecnología Defense Plus.', 110.00, 50, '2025-01-20', 1, 8, 1, 2), -- codpro 6
-- SHAMPOO HIGIENE - (4, 3, 1)
('Shampoo Antipulgas MisterPet 500ml', 'Fórmula con citronela, apta para perros y gatos.', 25.00, 70, '2025-02-15', 1, 4, 3, 1), -- codpro 7
-- HUESO DENTAL - (3, 5, 1)
('Huesos Dentales Pro Plan Medium x7', 'Snacks dentales para higiene bucal del perro mediano.', 40.00, 30, '2025-03-10', 1, 3, 5, 1), -- codpro 8
-- ARENA PARA GATO - (4, 3, 2)
('Arena Sanitaria Silice MisterPet 5kg', 'Arena absorbente de sílice para bandeja de gato.', 40.00, 80, '2025-01-25', 1, 4, 3, 2), -- codpro 9
-- CAMA GATO - (7, 6, 2)
('Cama Redonda Lujosa para Gato', 'Cama de terciopelo suave para gatos de hasta 5kg.', 75.00, 20, '2025-02-18', 1, 7, 6, 2), -- codpro 10
-- VESTIDO PERRO - (4, 6, 1)
('Ropa Impermeable MisterPet Talla M', 'Chaqueta impermeable para perros medianos, color azul.', 55.00, 35, '2025-03-05', 1, 4, 6, 1), -- codpro 11
-- PLATO COMIDA - (4, 2, 2)
('Plato Doble Cerámico para Gato', 'Comedero doble para agua y comida.', 28.00, 45, '2025-03-12', 1, 4, 2, 2), -- codpro 12
-- MEDICAMENTO - (5, 5, 1)
('Suplemento Omega 3 Hill\'s x60', 'Aceite de pescado para mejora de piel y pelo en perros.', 85.00, 20, '2025-02-28', 1, 5, 5, 1), -- codpro 13
-- JUGUETE RATÓN - (6, 4, 2)
('Juguete Kong Ratón con Sonido', 'Juguete de felpa interactivo para gatos.', 18.00, 50, '2025-02-22', 1, 6, 4, 2); -- codpro 14

-- EMPLEADO
delete from empleado;
INSERT INTO empleado (nomemp, apepemp, apememp, docemp, fecemp, diremp, telemp, celemp, coremp, usuemp, claemp, estemp, coddis, codrol, codsex, codtipd) VALUES
('Juan', 'Pérez', 'García', '12345678', '2024-12-01', 'Av. Siempre Viva 123', '4567890', '987654321', 'juanp@gmail.com', 'juanp', 'clave123', 1, 41, 1, 1, 1),
('María', 'López', 'Ramírez', '87654321', '2025-01-10', 'Calle Falsa 456', '1234567', '912345678', 'marial@gmail.com', 'marial', 'clave456', 1, 41, 2, 2, 1),
('Carlos', 'Torres', 'Mendoza', '11223344', '2025-02-15', 'Jr. Las Flores 789', '7654321', '999888777', 'carlost@gmail.com', 'carlost', 'clave789', 1, 41, 3, 1, 1),
('Lucía', 'Fernández', 'Quispe', '22334455', '2025-01-20', 'Av. Primavera 321', '6543210', '911223344', 'luciaf@gmail.com', 'luciaf', 'clave111', 1, 41, 4, 2, 1),
('Pedro', 'Ramírez', 'Salazar', '33445566', '2025-02-01', 'Calle Central 222', '7651234', '922334455', 'pedror@gmail.com', 'pedror', 'clave222', 1, 1, 3, 1, 1),
('Ana', 'Gómez', 'Martínez', '44556677', '2025-01-05', 'Av. Colonial 555', '7123456', '933445566', 'anag@gmail.com', 'anag', 'clave333', 1, 2, 3, 2, 1),
('Luis', 'Castro', 'Vargas', '55667788', '2025-02-10', 'Jr. Pinos 888', '7234567', '944556677', 'luisc@gmail.com', 'luisc', 'clave444', 1, 3, 3, 1, 1),
('Sofía', 'Reyes', 'Morales', '66778899', '2025-01-12', 'Av. Angamos 999', '7345678', '955667788', 'sofiar@gmail.com', 'sofiar', 'clave555', 1, 4, 3, 2, 1),
('Miguel', 'Flores', 'Huamán', '77889900', '2025-02-18', 'Calle San Martín 111', '7456789', '966778899', 'miguelf@gmail.com', 'miguelf', 'clave666', 1, 5, 3, 1, 1),
('Elena', 'Chávez', 'Rojas', '88990011', '2025-01-25', 'Av. Javier Prado 222', '7567890', '977889900', 'elenac@gmail.com', 'elenac', 'clave777', 1, 6, 3, 2, 1),
('José', 'Martínez', 'Paredes', '99001122', '2025-02-20', 'Av. Universitaria 333', '7678901', '988990011', 'josem@gmail.com', 'josem', 'clave888', 1, 7, 3, 1, 1),
('Patricia', 'Ramos', 'Delgado', '10111213', '2025-01-30', 'Calle Los Sauces 444', '7789012', '999101112', 'patriciar@gmail.com', 'patriciar', 'clave999', 1, 8, 3, 2, 1),
('Fernando', 'Gutiérrez', 'Silva', '12131415', '2025-02-25', 'Av. La Marina 555', '7890123', '900121314', 'fernandog@gmail.com', 'fernandog', 'clave000', 1, 9, 3, 1, 1),
('Gabriela', 'Vega', 'Ortiz', '13141516', '2025-01-18', 'Av. Benavides 666', '7901234', '911131415', 'gabrielav@gmail.com', 'gabrielav', 'claveabc', 1, 10, 3, 2, 1),
('Ricardo', 'Salas', 'Cruz', '14151617', '2025-02-28', 'Calle Las Camelias 777', '7912345', '922141516', 'ricardos@gmail.com', 'ricardos', 'clavexyz', 1, 11, 3, 1, 1);


-- proveedor
delete from proveedor;
INSERT INTO proveedor (nomprov, repprov, rucprov, dirprov, telprov, celprov, corprov, estprov, coddis) VALUES
('Distribuidora Alimento Premium', 'Alfredo Salas', '20123456789', 'Av. Pet Health 100', '7654321', '987654321', 'ventas@premiumfood.com', 1, 1), -- codprov 1
('Importadora Accesorios Pet', 'Elena Gómez', '20987654321', 'Calle Mascotas 200', '1234567', '912345678', 'contacto@accpet.com', 1, 2), -- codprov 2
('Logística de Pet Care', 'Marco Torres', '20876543210', 'Av. Grooming 300', '6543210', '999888777', 'info@petcarelog.com', 1, 3), -- codprov 3
('Distribuidora Suplementos Salud', 'Carla Fernández', '20111222334', 'Av. Vitality 400', '7654322', '988776655', 'ventas@suplesalud.com', 1, 4), -- codprov 4
('Mundo Kong Perú SAC', 'Javier Chávez', '20122334455', 'Calle Juguetes 500', '7654323', '977665544', 'ventas@mundokong.com', 1, 5), -- codprov 5
('Arena Sanitaria y Accesorios', 'María López', '20133445566', 'Av. Limpieza 600', '7654324', '966554433', 'ventas@arenasac.com', 1, 6), -- codprov 6
('Proveedora de Ropa y Cama', 'Carlos Torres', '20144556677', 'Av. Confort 700', '7654325', '955443322', 'ventas@ropacama.com', 1, 7); -- codprov 7


-- registro de compra
delete from registrocompra;
INSERT INTO registrocompra (feccom, estcom, codprov, codemp) VALUES
('2025-03-01 10:30:00', 1, 1, 2),
('2025-03-02 11:00:00', 1, 2, 2),
('2025-03-03 09:45:00', 1, 3, 2),
('2025-03-04 14:20:00', 1, 4, 3),
('2025-03-05 16:10:00', 1, 5, 3),
('2025-03-06 08:50:00', 1, 6, 3),
('2025-03-07 12:15:00', 1, 7, 3),
('2025-03-08 15:40:00', 1, 1, 2),
('2025-03-09 09:30:00', 1, 2, 2),
('2025-03-10 11:25:00', 1, 5, 3);

-- detalle registreo compra
USE MisterPet_BD;

delete from detalleregistrocompra;
INSERT INTO detalleregistrocompra (nrocom, codpro, cancom, precom) VALUES
-- Compra 1 (Alimentos Premium)
(1, 1, 100, 150.00),
(1, 4, 80, 100.00),

-- Compra 2 (Accesorios y Paseo)
(2, 5, 150, 25.00),
(2, 12, 100, 15.00),

-- Compra 3 (Higiene y Suplementos)
(3, 7, 200, 18.00),
(3, 13, 50, 70.00),

-- Compra 4 (Suplementos y Snacks)
(4, 8, 120, 30.00),
(4, 2, 90, 55.00),

-- Compra 5 (Juguetes)
(5, 3, 70, 35.00),
(5, 14, 100, 12.00),

-- Compra 6 (Higiene/Arena)
(6, 9, 250, 30.00),

-- Compra 7 (Camas y Ropa)
(7, 10, 40, 60.00),
(7, 11, 50, 45.00),

-- Compra 8 (Reposición Alimento)
(8, 6, 110, 95.00),
(8, 1, 90, 150.00),

-- Compra 9 (Reposición Accesorios)
(9, 5, 100, 25.00),
(9, 12, 80, 15.00),

-- Compra 10 (Reposición Juguetes)
(10, 3, 50, 35.00);

-- ---------------------------------------------------
-- MOSTRANDO INFORMACION (Prueba de inserción)
-- ---------------------------------------------------
select * from categoria;
select * from marca;
select * from tipomascota;
select * from distrito;
select * from sexo;
select * from tipodocumento;
select * from rol;
select * from producto;
select * from empleado;
select * from proveedor;
select * from registrocompra;
select * from detalleregistrocompra;

-- CRUZADAS (Productos y su clasificación)
select p.codpro,p.nompro,p.despro,p.prepro,p.canpro,p.fecing,
p.estpro,m.nommar,c.nomcat, tm.nomtipm from producto p
inner join marca m on p.codmar=m.codmar
inner join categoria c on p.codcat=c.codcat
inner join tipomascota tm on p.codtipm=tm.codtipm
where p.estpro=1;

-- ACTUALIZANDO INFORMACION
-- SIMPLES
update marca set nommar='Purina Pro Plan', estmar=1
where codmar=3;

-- CRUZADAS
update producto set prepro=195.00, canpro=120
where codpro=1;

-- ELIMINANDO INFORMACION (Logica)
update categoria set estcat=0 where codcat=5;
select * from categoria where estcat=1;

-- 2. RESTAURAR MODO SEGURO (Opcional, pero buena práctica)
SET SQL_SAFE_UPDATES = 1;






