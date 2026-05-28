package com.mycompany.recruivo1.models;

import java.io.Serializable;

/**
 * Abstract class representing a letter.
 */
public abstract class Letter implements Serializable {
    protected String recipientName;
    protected String content;

    public abstract String generateContent();

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
