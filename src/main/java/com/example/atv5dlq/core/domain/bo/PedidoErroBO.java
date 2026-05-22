package com.example.atv5dlq.core.domain.bo;

import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import com.example.atv5dlq.core.domain.enums.Severity;

public class PedidoErroBO {
    // @Id
    // private UUID errorId;

    private String queueName;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private Date timestamp;

    
    private String status;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    public String getQueueName() {
        return queueName;
    }

    public void setQueueName(String queueName) {
        this.queueName = queueName;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(int quantidadeItems) {
        this.severity = defineSeveridade(quantidadeItems);
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public Severity defineSeveridade(int quantidadeItems) {
        Severity severidade = null;
        if (quantidadeItems > 100) {
            severidade = Severity.HIGH;
        } 
        else if (quantidadeItems < 50) {
            severidade = Severity.LOW;
        } 
        else {
            severidade = Severity.MEDIUM;
        }

        return severidade;
    }
}