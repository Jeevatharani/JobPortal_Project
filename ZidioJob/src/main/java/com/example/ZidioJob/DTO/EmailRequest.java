package com.example.ZidioJob.DTO;

public class EmailRequest {
    private String to;
    private String subject;
    private String message;

    // Getter methods
    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public String getMessage() {
        return message;
    }

    // Setter methods
    public void setTo(String to) {
        this.to = to;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
