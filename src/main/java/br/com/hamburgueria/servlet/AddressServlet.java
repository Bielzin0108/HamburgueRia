package br.com.hamburgueria.servlet;

import br.com.hamburgueria.model.Address;
import br.com.hamburgueria.model.Customer;
import br.com.hamburgueria.repository.address.AddressRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/customer-filter/address")
public class AddressServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Customer user = (Customer) req.getSession().getAttribute("user");
        String cep = trim(req.getParameter("cep"));
        String street = trim(req.getParameter("street"));
        String neighborhood = trim(req.getParameter("neighborhood"));

        boolean valid = cep.matches("\\d{5}-?\\d{3}") && !street.isEmpty() && street.length() <= 150
                && !neighborhood.isEmpty() && neighborhood.length() <= 55;
        AddressRepository repository = new AddressRepository();
        if (!valid || repository.countAddressesByCustomerId(user.getId()) >= 5) {
            resp.sendRedirect("/cart?erro=" + (valid ? "limite" : "cadastro"));
            return;
        }
        repository.createAddress(new Address(cep, street, neighborhood, UUID.randomUUID(), user.getId()));
        resp.sendRedirect("/cart");
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
