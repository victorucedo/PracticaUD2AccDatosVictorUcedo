CREATE DATABASE IF NOT EXISTS neocity;
--
USE neocity;
--
CREATE TABLE IF NOT EXISTS fabricantes (
id_fabricante int auto_increment primary key,
nombre varchar(50) not null UNIQUE,
pais varchar(50),
fecha_fundacion date,
tipo varchar(50),
descripcion varchar(200));
--
CREATE TABLE IF NOT EXISTS ciudadanos (
id_ciudadano int auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(100) not null,
fecha_nacimiento date,
dni varchar(9) not null UNIQUE,
email varchar(100));
--
CREATE TABLE IF NOT EXISTS implantes (
id_implante int auto_increment primary key,
codigo varchar(20) not null UNIQUE,
id_fabricante int not null,
id_ciudadano int not null,
precio float not null,
fecha_fabricacion date,
descripcion varchar(200),
tipo varchar(30),
nivel int);
--
ALTER TABLE implantes
ADD FOREIGN KEY (id_fabricante) REFERENCES fabricantes(id_fabricante),
ADD FOREIGN KEY (id_ciudadano) REFERENCES ciudadanos(id_ciudadano);
