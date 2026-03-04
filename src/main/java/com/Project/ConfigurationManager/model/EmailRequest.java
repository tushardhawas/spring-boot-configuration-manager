package com.Project.ConfigurationManager.model;

public class EmailRequest {

    private String To;
    private String From;
    private String Body;

    public EmailRequest(String to, String body, String from) {
        To = to;
        Body = body;
        From = from;
    }

    public String getBody() {
        return Body;
    }

    public void setBody(String body) {
        Body = body;
    }

    public String getFrom() {
        return From;
    }

    public void setFrom(String from) {
        From = from;
    }

    public String getTo() {
        return To;
    }

    public void setTo(String to) {
        To = to;
    }
}
