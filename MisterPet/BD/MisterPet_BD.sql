
-- CREACION DE LA BASE DE DATOS
-- Si existe la base de datos la eliminamos
drop database if exists MisterPet_BD;
-- Creamos la base de datos
create database MisterPet_BD;

-- SELECCION DE LA BASE DE DATOS
use MisterPet_BD;

-- ---------------------------------------------------
-- 1. TABLAS SIMPLES (Catálogos)
-- ---------------------------------------------------
-- categoria
create table categoria(
codcat int primary key auto_increment,
nomcat varchar(30) binary character set utf8mb4 collate utf8mb4_unicode_ci not null,
estcat bit not null
)engine=InnoDB character set=utf8mb4;

-- marca
create table marca(
codmar int primary key auto_increment,
nommar varchar(30) binary character set utf8mb4 collate utf8mb4_unicode_ci not null,
estmar bit not null
)engine=InnoDB character set=utf8mb4;

-- rol
drop table if exists rol;
create table rol(
codrol int primary key auto_increment,
nomrol varchar(20) binary character set utf8 collate utf8_bin not null,
estrol bit not null
)engine=InnoDB character set utf8;

-- sexo 
drop table if exists sexo;
create table sexo(
codsex int primary key auto_increment,
nomsex varchar(15) binary character set utf8 collate utf8_bin not null,
estsex bit not null
)engine=InnoDB character set utf8;

-- distrito 
drop table if exists distrito;
create table distrito(
coddis int primary key auto_increment,
nomdis varchar(40) binary character set utf8 collate utf8_bin not null,
estdis bit not null
)engine=InnoDB character set=utf8;

-- tipodocumento 
drop table if exists tipodocumento;
create table tipodocumento(
codtipd int primary key auto_increment,
nomtipd varchar(20) binary character set utf8 collate utf8_bin not null,
esttipd bit not null
)engine=InnoDB character set=utf8;

--  Tipo de Mascota
create table tipomascota(
codtipm int primary key auto_increment,
nomtipm varchar(20) binary character set utf8 collate utf8_bin not null,
esttipm bit not null
)engine=InnoDB character set=utf8;

-- ---------------------------------------------------
-- 2. TABLAS CRUZADAS (Entidades)
-- ---------------------------------------------------
-- producto
create table producto(
codpro int primary key auto_increment,
nompro varchar(60) binary character set utf8mb4 collate utf8mb4_unicode_ci not null,
despro varchar(300) binary character set utf8mb4 collate utf8mb4_unicode_ci not null,
prepro double not null,
canpro int not null, -- Stock actual
fecing date not null,
estpro bit not null,
codmar int not null,
codcat int not null,
codtipm int not null, -- FK de Tipo Mascota
foreign key (codmar) references marca(codmar),
foreign key (codcat) references categoria(codcat),
foreign key (codtipm) references tipomascota(codtipm)
)engine=InnoDB character set=utf8mb4;

-- empleado
drop table if exists empleado;
create table empleado(
codemp int primary key auto_increment,
nomemp varchar(40) binary character set utf8 collate utf8_bin not null,
apepemp varchar(30) binary character set utf8 collate utf8_bin not null,
apememp varchar(30) binary character set utf8 collate utf8_bin not null,
docemp varchar(20) not null unique,
fecemp date not null,
diremp varchar(300) binary character set utf8 collate utf8_bin not null,
telemp varchar(7) null,
celemp varchar(9) not null,
coremp varchar(40) binary character set utf8 collate utf8_bin not null,
usuemp varchar(40) binary character set utf8 collate utf8_bin not null unique,
claemp varchar(40) binary character set utf8 collate utf8_bin not null,
estemp bit not null,
coddis int not null,
codrol int not null,
codsex int not null,
codtipd int not null,
foreign key (coddis) references distrito(coddis),
foreign key (codrol) references rol(codrol),
foreign key (codsex) references sexo(codsex),
foreign key (codtipd) references tipodocumento(codtipd)
)engine=InnoDB character set=utf8;

-- proveedor
drop table if exists proveedor;
create table proveedor(
codprov int primary key auto_increment,
nomprov varchar(40) binary character set utf8 collate utf8_bin not null,
repprov varchar(80) binary character set utf8 collate utf8_bin not null,
rucprov varchar(11) not null unique,
dirprov varchar(300) binary character set utf8 collate utf8_bin not null,
telprov varchar(7) null,
celprov varchar(9) not null,
corprov varchar(40) binary character set utf8 collate utf8_bin not null,
estprov bit not null,
coddis int not null,
foreign key (coddis) references distrito(coddis)
)engine=InnoDB character set=utf8;

-- ---------------------------------------------------
-- 3. MAESTRO - DETALLE 
-- ---------------------------------------------------

-- registrocompra 
CREATE TABLE registrocompra
(
	nrocom INTEGER PRIMARY KEY AUTO_INCREMENT,
	feccom DATETIME NOT NULL,
	estcom BIT NOT NULL, -- 1: Registrada / 0: Anulada
	codprov INTEGER NOT NULL,
	codemp INTEGER NOT NULL,
    foreign key (codprov) references proveedor(codprov),
    foreign key (codemp) references empleado(codemp)
)engine=InnoDB character set=utf8;

ALTER TABLE registrocompra
ADD COLUMN totalcom DECIMAL(10,2) NOT NULL DEFAULT 0;



-- detalleregistrocompra 
CREATE TABLE detalleregistrocompra
(
	nrodetcom INTEGER PRIMARY KEY AUTO_INCREMENT,
    nrocom INTEGER NOT NULL,
	codpro INTEGER NOT NULL,
	cancom INTEGER NOT NULL, -- Cantidad comprada
	precom DOUBLE NOT NULL, -- Precio de compra unitario
	foreign key (nrocom) references registrocompra(nrocom),
    foreign key (codpro) references producto(codpro)
)engine=InnoDB character set=utf8;



SHOW TABLES;



