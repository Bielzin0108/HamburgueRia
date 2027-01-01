package br.com.hamburgueria.repository.customer;

import br.com.hamburgueria.config.ConnectionPoolConfig;
import br.com.hamburgueria.model.Customer;
import br.com.hamburgueria.model.enums.TypeCustomer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class CustomerRepository {

    // Retorna false quando já existe um cliente com o mesmo e-mail
    public boolean createCustomer(Customer customer) {
        String SQL = "INSERT INTO CUSTOMER (NAME, EMAIL, PASSWORD, TYPE) VALUES (?, ?, ?, ?) ON CONFLICT DO NOTHING";

        try (Connection con = ConnectionPoolConfig.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(SQL)) {
            preparedStatement.setString(1, customer.getName());
            preparedStatement.setString(2, customer.getEmail());
            preparedStatement.setString(3, customer.getPassword());
            preparedStatement.setString(4, customer.getType().toString());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível criar o cliente", e);
        }
    }

    // Busca o cliente pelo e-mail para obter a senha criptografada que está no BD
    public Customer findCustomerByEmail(String email) {
        return find("SELECT * FROM CUSTOMER WHERE EMAIL = ?", email);
    }

    public Customer findCustomerById(UUID id) {
        return find("SELECT * FROM CUSTOMER WHERE ID = ?", id);
    }

    // Retorna null quando nenhum cliente é encontrado
    private Customer find(String sql, Object param) {
        try (Connection con = ConnectionPoolConfig.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql)) {
            preparedStatement.setObject(1, param);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Customer(
                        rs.getString("NAME"),
                        rs.getString("EMAIL"),
                        rs.getString("PASSWORD"),
                        TypeCustomer.valueOf(rs.getString("TYPE")),
                        rs.getObject("ID", UUID.class));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível buscar o cliente", e);
        }
    }
}
