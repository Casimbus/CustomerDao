package app;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CustomerDao {
    private final JdbcTemplate jdbcTemplate;
    public CustomerDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (first_name, middle_name, last_name, email, social_security_number) " +
                "VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                customer.getFullName().getFirstName(),
                customer.getFullName().getMiddleName(),
                customer.getFullName().getLastName(),
                customer.getEmail(),
                customer.getSocialSecurityNumber()
        );
    }
    public Customer findById(int id) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new CustomerRowMapper(), id);
    }


    public void updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET first_name=?, middle_name=?, last_name=?, email=?, social_security_number=? WHERE id=?";
        jdbcTemplate.update(sql,
                customer.getFullName().getFirstName(),
                customer.getFullName().getMiddleName(),
                customer.getFullName().getLastName(),
                customer.getEmail(),
                customer.getSocialSecurityNumber(),
                customer.getId()
        );
    }

    public boolean deleteCustomer(int id) {
        String sql = "DELETE FROM customers WHERE id = ?";
        return jdbcTemplate.update(sql, id) > 0;
    }


    public List<Customer> getCustomers() {
        String sql = "SELECT * FROM customers";
        return jdbcTemplate.query(sql, new CustomerRowMapper());
    }

    private static class CustomerRowMapper implements RowMapper<Customer> {
        @Override
        public Customer mapRow(ResultSet rs, int rowNum) throws SQLException {
            FullName fullName = new FullName(
                    rs.getString("first_name"),
                    rs.getString("middle_name"),
                    rs.getString("last_name")
            );
            return new Customer(
                    rs.getInt("id"),
                    fullName,
                    rs.getString("email"),
                    rs.getString("social_security_number")
            );
        }
    }
}
