/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


/**
 *
 * @author alunocmc
 */
//essa classe é responsavel apenas por trabalhar no BD

public class ClienteDAO {
        public static final String INSERT = "INSERT INTO clientes (nome,cpf,telefone,endereco) VALUES (?.?.?.?)";
        public static final String SELECT_ALL = "SELECT * FROM clientes"; 
         //método cadastrar
        //para cadastrar voce deve ter um cliente preenchido
        public void cadastrar(Cliente cliente){
        //criando conexão com BD
        Connection con = null;
        PreparedStatement pstmt = null;
         try{   //puxando a conexão da pasta util puxando o metódo Conecta banco
                  con = util.Conectabanco.getConexao();
                  //criando o insert
                  pstmt = con.prepareStatement(INSERT);
                  //os comandos set String serve para trocar a primeira interrogação pelo nome do cliente
                  //assim sucessivamente
                  pstmt.setString(1,cliente.getNome());
                  pstmt.setString(2,cliente.getCpf());
                  pstmt.setString(3,cliente.getTelefone());
                  pstmt.setString(4,cliente.getEndereco());
                  //executa o comando e manda pro BD fazer o insert
                  pstmt.execute();
                  //nesse catch qualquer exception no caso erro ele força o programa a parar
         } catch (Exception e){
             //RuntimeException força a parada do programa     
             throw new RuntimeException(e);
         } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
         }
         }
}

//prepared statement?
//public static pra que serve e quando usar? variavel que nao se altera o valor
//try catch (e) (ex)?
//diferença entre classe com metodo main e uma classe comum
//public static void main é um programinha na classe java 