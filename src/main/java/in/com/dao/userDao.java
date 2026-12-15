package in.com.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import in.com.model.user;

@Repository
public class userDao {

    private final JdbcTemplate jdbcTemplate;

    public userDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

   
    public boolean existsUser(String username, String email) {

    	String sql = "SELECT COUNT(*) FROM User WHERE username = ? OR email = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, username, email);

        return count != null && count > 0;
    }

   
    public int registerUser(user user) {

    	String sql = "INSERT INTO User (username, email, password_hash, role) VALUES (?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                user.getUsername(),
                user.getEmail(),
                user.getPasswordHash(),
                user.getRole()
        );
    }

    
    public user findByUsername(String username) {

    	String sql = "SELECT * FROM User WHERE username = ?";

        RowMapper<user> rowMapper = (rs, rowNum) -> {

            user u = new user();

            u.setId(rs.getLong("id"));
            u.setUsername(rs.getString("username"));
            u.setEmail(rs.getString("email"));
            u.setPasswordHash(rs.getString("password_hash"));
            u.setRole(rs.getString("role"));

            return u;
        };

        return jdbcTemplate.query(
                sql, rowMapper, username
        ).stream().findFirst().orElse(null);
    }
}