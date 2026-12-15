package in.com.model;

import java.sql.Timestamp;

public class feedback {

    private long id;
    private long userId;
    private String message;
    private Timestamp createdAt;

    public feedback() {
    }

    public feedback(long id, long userId, String message,
                    Timestamp createdAt) {

        this.id = id;
        this.userId = userId;
        this.message = message;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}