DROP DATABASE IF EXISTS peliculas;
create database peliculas;
use peliculas;

create table usuarios(
	id_usuario int primary key auto_increment,
	nombre varchar(100)
);

create table peliculas(
	id_pelicula int primary key auto_increment,
	nombre_pelicula varchar(100),
    duracion double
);

create table lista_peliculas(
	id_pelicula int,
    id_usuario int,
	nombre_lista varchar(100),
    primary key (id_pelicula, id_usuario),
    foreign key (id_pelicula) references peliculas(id_pelicula),
    foreign key (id_usuario) references usuarios(id_usuario)
);