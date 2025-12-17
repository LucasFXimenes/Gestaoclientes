/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testes;

import java.sql.SQLException;

/**
 *
 * @author alunocmc
 */
public class TestaConexao {

    /**
     * @param args the command line arguments
     */
    //criando uma exeção nesse metodo main
    public static void main(String[] args) throws SQLException {
        // vai no pacote util procure o conecta banco e dentro dela encontre o metodo conexao
        java.sql.Connection con = util.Conectabanco.getConexao();
        if (con != null){
            System.out.println("Sucesso de conexão");
            con.close();
        }
        else {
            System.out.println("Erro ao se conectar");
        }
      }
    
}
