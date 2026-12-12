package in.gov.ap.yatramitra.dto;

import jakarta.validation.constraints.NotBlank;

public class AssistantQueryRequest {
    @NotBlank(message = "Query cannot be empty")
    private String query;
    private String language = "en";
    private String sessionId;

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
}
