# Biblioteca Digital UNTEC

Aplicacion web Java EE con patron MVC (Servlet + JSP + DAO + MySQL).

## Requisitos

- Java 17 o superior
- Maven 3.6+
- MySQL 8.x
- Apache Tomcat 9.x

## Configuracion de la base de datos

1. Inicia MySQL
2. Ejecuta el script de inicializacion:
   mysql -u root -p < src/main/resources/init.sql

Si tus credenciales son distintas a root/root, edita:
   src/main/java/cl/untec/biblioteca/util/ConexionDB.java

## Compilar y desplegar

   mvn clean package
   cp target/biblioteca-digital.war /ruta/a/tomcat/webapps/

Accede en: http://localhost:8080/biblioteca-digital/login

## Credenciales de prueba

   Email:    admin@untec.cl
   Password: admin123

## Estructura del proyecto

   dao/      LibroDAO, UsuarioDAO, PrestamoDAO
   filtro/   AuthFilter
   modelo/   Libro, Usuario, Prestamo
   servlet/  LoginServlet, LibroServlet, PrestamoServlet
   util/     ConexionDB
