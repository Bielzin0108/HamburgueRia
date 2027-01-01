package br.com.hamburgueria.servlet;

import br.com.hamburgueria.model.Customer;
import br.com.hamburgueria.model.OrderProduct;
import br.com.hamburgueria.model.Product;
import br.com.hamburgueria.repository.address.AddressRepository;
import br.com.hamburgueria.repository.product.ProductRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Customer user = (Customer) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect("/login");
            return;
        }

        List<Product> products = new ArrayList<>();
        Map<UUID, Integer> cart = CartCookie.ler(req);
        double subtotal = 0;
        for (OrderProduct item : loadItems(cart)) {
            products.add(new ProductRepository().findProductById(item.getProductId()));
            subtotal += item.getPrice() * item.getQuantity();
        }

        req.setAttribute("addresses", new AddressRepository().findAllAddressByCustomerId(user.getId()));
        req.setAttribute("productsCart", products);
        req.setAttribute("quantities", cart);
        req.setAttribute("subtotal", subtotal);
        req.getRequestDispatcher("/cart.jsp").forward(req, resp);
    }

    // Monta os itens com o preço atual do banco. Produtos que não existem mais são ignorados.
    static List<OrderProduct> loadItems(Map<UUID, Integer> cart) {
        List<OrderProduct> items = new ArrayList<>();
        ProductRepository productRepository = new ProductRepository();
        cart.forEach((productId, quantity) -> {
            Product product = productRepository.findProductById(productId);
            if (product != null) {
                OrderProduct item = new OrderProduct();
                item.setProductId(productId);
                item.setQuantity(quantity);
                item.setPrice(product.getPrice());
                items.add(item);
            }
        });
        return items;
    }
}
