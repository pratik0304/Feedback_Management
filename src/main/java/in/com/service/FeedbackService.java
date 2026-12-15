package in.com.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.com.dao.feedbackDao;
import in.com.model.feedback;

@Service
public class FeedbackService {

    private final feedbackDao feedbackDao;

    public FeedbackService(feedbackDao feedbackDao) {
        this.feedbackDao = feedbackDao;
    }


    public int addFeedback(long userId, feedback f) {

        f.setUserId(userId);

        return feedbackDao.addFeedback(f);
    }

    
    public List<feedback> getUserFeedback(long userId) {

        return feedbackDao.getUserFeedback(userId);
    }

    
    public String updateFeedback(long id, long userId, String message) {

        int result = feedbackDao.updateFeedback(id, userId, message);

        if (result > 0) {
            return "Feedback updated successfully!";
        }

        return "Feedback not found or unauthorized!";
    }

   
    public List<feedback> getAllFeedback(String role) {

        if (!"ADMIN".equals(role)) {
            throw new SecurityException("Access denied!");
        }

        return feedbackDao.getAllFeedback();
    }

    
    public feedback getFeedbackById(long id, String role) {

        if (!"ADMIN".equals(role)) {
            throw new SecurityException("Access denied!");
        }

        return feedbackDao.getFeedbackById(id);
    }

    
    public String deleteFeedback(long id, String role) {

        if (!"ADMIN".equals(role)) {
            throw new SecurityException("Access denied!");
        }

        int result = feedbackDao.deleteFeedback(id);

        if (result > 0) {
            return "Feedback deleted successfully!";
        }

        return "Feedback not found!";
    }
    
    public String deleteUserFeedback(long id, long userId) {

        int result = feedbackDao.deleteUserFeedback(id, userId);

        if (result > 0) {
            return "Feedback deleted successfully!";
        }

        return "Feedback not found!";
    }
}
