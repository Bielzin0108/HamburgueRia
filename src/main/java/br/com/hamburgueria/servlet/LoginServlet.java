package br.com.hamburgueria.servlet;


import br.com.hamburgueria.filter.SessionFilter;
import br.com.hamburgueria.model.Customer;
import br.com.hamburgueria.repository.customer.CustomerRepository;
import br.com.hamburgueria.security.AuthCookie;
import br.com.hamburgueria.security.Criptografia;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        req.setAttribute("successMessage", session.getAttribute("successMessage"));
        session.removeAttribute("successMessage");
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Esse método recebe os parâmetros do e-mail e senha;
        String email = req.getParameter("email");
        String senha = req.getParameter("senha");

        // Instancia o objeto da classe CustomerRepository
        CustomerRepository customerRepository = new CustomerRepository();

        // Chama o método findCustomerByEmail para buscar o e-mail fornecido no cadastro em nosso BD.
        Customer customer = customerRepository.findCustomerByEmail(email);


        // Compara a senha fornecida com o hash salvo no BD
        if (customer == null || !Criptografia.conferir(senha, customer.getPassword())) {
            req.setAttribute("errorMessage", "Email ou senha incorretos!");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        // Se a senha for correta, ele é redirecionado para a home.
        SessionFilter.login(req.getSession(), customer);
        AuthCookie.gravar(req, resp, customer.getId());
        resp.sendRedirect("/home");
    }
}
