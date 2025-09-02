package com.springboot.project._01_model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long messageId;

    @ManyToOne
    @JoinColumn(name = "posted_by", nullable = false)
    private Account postedBy;

    private String messageText;

    private LocalDateTime timePostedEpoch;

    public Message() {}

    public Message(Long messageId, Account postedBy, String messageText, LocalDateTime timePostedEpoch) {
        this.messageId = messageId;
        this.postedBy = postedBy;
        this.messageText = messageText;
        this.timePostedEpoch = timePostedEpoch;
    }

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public Account getPostedBy() {
        return postedBy;
    }

    public void setPostedBy(Account postedBy) {
        this.postedBy = postedBy;
    }

    public String getMessageText() {
        return messageText;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }

    public LocalDateTime getTimePostedEpoch() {
        return timePostedEpoch;
    }

    public void setTimePostedEpoch(LocalDateTime timePostedEpoch) {
        this.timePostedEpoch = timePostedEpoch;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Message message = (Message) o;
        return Objects.equals(messageId, message.messageId) && Objects.equals(postedBy, message.postedBy) && Objects.equals(messageText, message.messageText) && Objects.equals(timePostedEpoch, message.timePostedEpoch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(messageId, postedBy, messageText, timePostedEpoch);
    }

    @Override
    public String toString() {
        return "Message{" +
                "messageId=" + messageId +
                ", postedBy=" + postedBy +
                ", messageText='" + messageText + '\'' +
                ", timePostedEpoch=" + timePostedEpoch +
                '}';
    }
}
