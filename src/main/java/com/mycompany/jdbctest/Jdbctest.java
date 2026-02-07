package com.mycompany.jdbctest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Usuario
 */
public class Jdbctest {

    public static void main(String[] args) {
        String usuario= "root";
        String contraseña="";
        String url="jdbc:mysql://localhost:3308/jdbctest";
        Connection conexion;
        Statement statement ;
        ResultSet resultset;
        
        try {
            conexion=DriverManager.getConnection(url, usuario, contraseña);
            statement=conexion.createStatement();
            statement.execute("""
                              CREATE TABLE IF NO EXISTS usuarionew (id INT AUTO_INCREMENT
                              PRIMARY KEY, nombre VARCHAR(50);
                              """);
            statement.execute("INSERT INTO `usuarios_f` (`nombre`, `id`, `contras`) VALUES ('css', NULL, '1234');");
            System.out.println("usuario ingresado a la BD");
           
           
        //2da parte evidencia    
            
            resultset = statement.executeQuery("SELECT * FROM usuarios_f");

             //esto es el elemento que recibe, permite saber si existe un usuario 
            //y si sigue existiendo sigue ejecutando el while
            while (resultset.next()){
                int id =resultset.getInt("id");
              System.out.println(resultset.getInt("id"));  
              System.out.println(resultset.getString("nombre"));
                System.out.println("id: " + id + "Nombre: " + nombre);
              }
            
            //se actualizan los datos
            statement.executeUpdate("UPDATE `usuarios_f` SET `nombre` = 'juancho de la espriella'");
            System.out.println("EL USUARIO SE ACTUALIZO");
            
            statement.execute("DELETE FROM usuarios_f WHERE nombre ='juan';");
            System.out.println("USUARIO ELIMINADO");
        } catch (SQLException ex) {
            System.getLogger(Jdbctest.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
          
    }
   
}                   

           
                        
            //rs=statement.executeQuery("");//enviar una consulta ala bd y ejecutar ala consul
            
            
           
           
           

