package br.com.hamburgueria.servlet;


import br.com.hamburgueria.model.Customer;
import br.com.hamburgueria.model.enums.TypeCustomer;
import br.com.hamburgueria.repository.customer.CustomerRepository;
import br.com.hamburgueria.security.Criptografia;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/cadastro")
public class CadastroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String nome = req.getParameter("nome");

        String email = req.getParameter("email");

        String senha = req.getParameter("senha");

        String confirmar_senha = req.getParameter("confirmar-senha");


        if (nome == null || nome.trim().length() < 3 || email == null || !email.contains("@")
                || senha == null || senha.length() < 8) {
            fail(req, resp, "Preencha todos os campos. A senha precisa de pelo menos 8 caracteres.");
            return;
        }
        if (!senha.equals(confirmar_senha)) {
            fail(req, resp, "As senhas não são iguais!");
            return;
        }

        Customer customer = new Customer(nome.trim(), email.trim(), Criptografia.gerarHash(senha), TypeCustomer.CLIENTE);
        if (!new CustomerRepository().createCustomer(customer)) {
            fail(req, resp, "Já existe uma conta com esse e-mail.");
            return;
        }
        req.getSession().setAttribute("successMessage", "O usuário foi cadastrado com sucesso!");
        resp.sendRedirect("/login");
    }

    private void fail(HttpServletRequest req, HttpServletResponse resp, String message) throws ServletException, IOException {
        req.setAttribute("errorMessage", message);
        req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
    }
}
