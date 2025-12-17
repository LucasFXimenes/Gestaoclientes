/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testes;

import modelo.Cliente;

/**
 *
 * @author alunocmc
 */
public class CadastraCliente {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // metódo construtor da classe cliente que esta dentro do pacote modelo
        //criou o cliente
        modelo.Cliente cliente = new modelo.Cliente();
        //prencheu os atributos da classe cliente
        cliente.setNome("Cliente 1");
        cliente.setCpf("111.111.111-11");
        cliente.setEndereco("Rua 10 numero 7");
        cliente.setTelefone("(11)95959-5959");
        
        //criando um objeto da classe cliente DAO para executar o método cadastrar
        dao.ClienteDAO cdao = new dao.ClienteDAO();
        cdao.cadastrar(cliente);
        System.out.println("Cliente "+ cliente.getNome() +"cadastrado com sucesso!");
    }
    
}
