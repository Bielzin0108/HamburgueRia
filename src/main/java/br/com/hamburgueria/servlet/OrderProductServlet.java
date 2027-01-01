package br.com.hamburgueria.servlet;

import br.com.hamburgueria.repository.product.ProductRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@WebServlet("/customer-filter/order-product")
public class OrderProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("/cart");
    }

    // Adiciona o produto ao carrinho, ou remove quando "remove" é enviado
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID productId;
        int quantity = 0;
        boolean remove = req.getParameter("remove") != null;
        try {
            productId = UUID.fromString(String.valueOf(req.getParameter("product_id")));
            if (!remove) {
                quantity = Integer.parseInt(req.getParameter("quantity").trim());
            }
        } catch (RuntimeException e) {
            resp.sendRedirect("/home");
            return;
        }

        Map<UUID, Integer> cart = CartCookie.ler(req);
        if (remove) {
            cart.remove(productId);
        } else {
            if (quantity < 1 || new ProductRepository().findProductById(productId) == null) {
                resp.sendRedirect("/home");
                return;
            }
            cart.put(productId, Math.min(cart.getOrDefault(productId, 0) + Math.min(quantity, CartCookie.QUANTIDADE_MAXIMA),
                    CartCookie.QUANTIDADE_MAXIMA));
        }
        CartCookie.gravar(req, resp, cart);
        resp.sendRedirect("/cart");
    }
}
