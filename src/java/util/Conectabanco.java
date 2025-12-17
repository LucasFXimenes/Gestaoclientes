/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author alunocmc
 */
//essa classe foi criada para ser executada somente uma vez no código.
public class Conectabanco {

        public static Connection getConexao() {
        Connection con = null;
             /**tratamento de erro */
            try {
               /**registra driver */
                Class.forName("org.mysql.Driver");
                 /**obtendo conexão com o BD*/
                con = DriverManager.getConnection("jdbc:mysql://localhost:33/dbloja","root","3306");
                  /**tratamento de erro criando excessões */
                  } catch (ClassNotFoundException ex) { 
                            throw new RuntimeException(ex);
                  } catch (SQLException ex){
                      throw new RuntimeException (ex);
                  }
                   /**retornar conexão */
                  return con;
        } 
}
