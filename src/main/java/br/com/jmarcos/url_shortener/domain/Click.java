package br.com.jmarcos.url_shortener.domain;

import java.time.LocalDateTime;

public class Click {
    private Long id;
    private Url url;
    private LocalDateTime accessedAt;
    private String ipAddress;
    private String userAgent;
    
    public Click() {
    }

    public Click(Long id, Url url, LocalDateTime accessedAt, String ipAddress, String userAgent) {
        this.id = id;
        this.url = url;
        this.accessedAt = accessedAt;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Url getUrl() {
        return url;
    }
    public void setUrl(Url url) {
        this.url = url;
    }
    public LocalDateTime getAccessedAt() {
        return accessedAt;
    }
    public void setAccessedAt(LocalDateTime accessedAt) {
        this.accessedAt = accessedAt;
    }
    public String getIpAddress() {
        return ipAddress;
    }
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    public String getUserAgent() {
        return userAgent;
    }
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
}
