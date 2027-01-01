package br.com.hamburgueria.servlet;

import br.com.hamburgueria.model.Customer;
import br.com.hamburgueria.model.Order;
import br.com.hamburgueria.model.OrderProduct;
import br.com.hamburgueria.repository.address.AddressRepository;
import br.com.hamburgueria.repository.order.OrderRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@WebServlet("/customer-filter/order")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("/cart");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Customer user = (Customer) req.getSession().getAttribute("user");
        List<OrderProduct> items = CartServlet.loadItems(CartCookie.ler(req));
        String selectedAddress = req.getParameter("selectedAddress");

        // O endereço precisa ser do próprio cliente
        UUID addressId = new AddressRepository().findAllAddressByCustomerId(user.getId()).stream()
                .map(address -> address.getId())
                .filter(id -> id.toString().equals(selectedAddress))
                .findFirst().orElse(null);
        if (items.isEmpty() || addressId == null) {
            resp.sendRedirect("/cart?erro=" + (items.isEmpty() ? "vazio" : "endereco"));
            return;
        }

        double total = items.stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();
        Order order = new Order(UUID.randomUUID(), total, new Date(System.currentTimeMillis()), user.getId(), addressId);
        new OrderRepository().create(order, items);

        CartCookie.gravar(req, resp, Collections.emptyMap());
        resp.sendRedirect("/cart?pedido=" + order.getId().toString().substring(0, 8));
    }
}
