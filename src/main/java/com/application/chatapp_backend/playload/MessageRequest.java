package com.application.chatapp_backend.playload;

public class MessageRequest {
    private String content;
    private String sender;
    private String roomId;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public MessageRequest(String content, String roomId, String sender) {
        this.content = content;
        this.roomId = roomId;
        this.sender = sender;
    }
}
