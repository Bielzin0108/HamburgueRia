package br.com.hamburgueria.repository.order;

import br.com.hamburgueria.config.ConnectionPoolConfig;
import br.com.hamburgueria.model.Order;
import br.com.hamburgueria.model.OrderProduct;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class OrderRepository {

    // Salva o pedido e os itens na mesma transação, para não existir pedido incompleto
    public void create(Order order, List<OrderProduct> items) {
        String insertOrder = "INSERT INTO ORDERS (ID, MAX_PRICE, CREATED_AT, CUSTOMER_ID, ADDRESS_ID) VALUES (?, ?, ?, ?, ?)";
        String insertItem = "INSERT INTO ORDERS_PRODUCT (ORDERS_ID, PRODUCT_ID, QUANTITY) VALUES (?, ?, ?)";

        try (Connection connection = ConnectionPoolConfig.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement orderStatement = connection.prepareStatement(insertOrder);
                 PreparedStatement itemStatement = connection.prepareStatement(insertItem)) {
                orderStatement.setObject(1, order.getId());
                orderStatement.setDouble(2, order.getMaxPrice());
                orderStatement.setDate(3, new Date(order.getCreatedAt().getTime()));
                orderStatement.setObject(4, order.getCustomerId());
                orderStatement.setObject(5, order.getAddressId());
                orderStatement.executeUpdate();

                for (OrderProduct item : items) {
                    itemStatement.setObject(1, order.getId());
                    itemStatement.setObject(2, item.getProductId());
                    itemStatement.setInt(3, item.getQuantity());
                    itemStatement.addBatch();
                }
                itemStatement.executeBatch();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível salvar o pedido", e);
        }
    }
}
