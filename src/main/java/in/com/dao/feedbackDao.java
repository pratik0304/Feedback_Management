package in.com.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import in.com.model.feedback;

@Repository
public class feedbackDao {



    private final JdbcTemplate jdbcTemplate;

    public feedbackDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

  
    public int addFeedback(feedback feedback) {

        String sql = "INSERT INTO feedback (user_id, message) VALUES (?, ?)";

        return jdbcTemplate.update(
                sql,
                feedback.getUserId(),
                feedback.getMessage()
        );
    }

    
    public List<feedback> getUserFeedback(long userId) {

        String sql = "SELECT * FROM feedback WHERE user_id = ?";

        return jdbcTemplate.query(sql, feedbackMapper, userId);
    }

    
    public List<feedback> getAllFeedback() {

        String sql = "SELECT * FROM feedback";

        return jdbcTemplate.query(sql, feedbackMapper);
    }

    
    public feedback getFeedbackById(long id) {

        String sql = "SELECT * FROM feedback WHERE id = ?";

        List<feedback> list =
                jdbcTemplate.query(sql, feedbackMapper, id);

        return list.isEmpty() ? null : list.get(0);
    }

    
    public int updateFeedback(long id, long userId, String message) {

        String sql = "UPDATE feedback SET message = ? "
                   + "WHERE id = ? AND user_id = ?";

        return jdbcTemplate.update(sql, message, id, userId);
    }



    public int deleteFeedback(long id) {

        String sql = "DELETE FROM feedback WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }



    private final RowMapper<feedback> feedbackMapper = (rs, rowNum) -> {

        feedback feedback = new feedback();

        feedback.setId(rs.getLong("id"));
        feedback.setUserId(rs.getLong("user_id"));
        feedback.setMessage(rs.getString("message"));
        feedback.setCreatedAt(rs.getTimestamp("created_at"));

        return feedback;
    };
    
    public int deleteUserFeedback(long id, long userId) {
        String sql = "DELETE FROM feedback WHERE id = ? AND user_id = ?";
        return jdbcTemplate.update(sql, id, userId);
    }
}
