/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controle;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Cliente;
import dao.ClienteDAO;

/**
 *
 * @author alunocmc
 */
//é o que informa o tom catch que esse é o endereço do meu servlet (servidor)
@WebServlet(name = "ControleCliente", urlPatterns = {"/ControleCliente"})
//Clase Controle cliente é extendida pela biblioteca (pacote) importado javax.servlet
public class ControleCliente extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            String acao = request.getParameter("acao") ;
            if ("Cadastrar".equalsIgnoreCase(acao)){
                //se apertar o botao cadastrar instancia esse objeto
                //crie o objeto usando o metodo construtor dele
                //quando estao em pacotes diferentes voce deve dizer em qual pacote aquela classe esta
                //ou importa la em cima como uma biblioteca para nao precisar chamar mais de uma vez
                modelo.Cliente cliente = new modelo.Cliente();
                //aqui como eu importei eu faço chamada ao cliente direto
                //se o nome do campo for o mesmo do atributo o netBeans faz os set automaticamente
                cliente.setNome(request.getParameter("txNome"));
                cliente.setCpf(request.getParameter("txCpf"));
                cliente.setEndereco(request.getParameter("txEndereco"));
                cliente.setTelefone(request.getParameter("txTelefone"));
                
                //criando objeto da classe DAO para realizar o metodo cadastrar
                dao.ClienteDAO cdao = new dao.ClienteDAO();
                //pede para o objeto cdao criar o metodo cadastrar
                //no caso ele vai cadastrar o objeto cliente criamo acima
                cdao.cadastrar(cliente);
                //colocando dentro do request um atributo mensagem
                request.setAttribute("mensagem", "cadastrado com sucesso");
                //dispachando esse atributo
                request.getRequestDispatcher("sucesso.jsp").forward (request,response);
                
            }
            
         }catch (Exception e){
             //criando um atributo chamado erro e dentro dele colocando a excessão
             request.setAttribute("erro", e);
             request.getRequestDispatcher("erro.jsp").forward (request, response);
         }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
