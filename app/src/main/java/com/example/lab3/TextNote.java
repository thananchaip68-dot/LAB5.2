package com.example.lab3;

public class TextNote extends Note {
    private String content;

    public TextNote(String title, String date, String content) {
        super(title, date);
        this.content = content;
    }

    public TextNote() {
        super();
    }

    @Override
    public void getSummary() {
        System.out.println("TextNote Summary: " + getsummary());
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public String getsummary() {
        String userInfo = (getUser() != null) ? "\nUser: " + getUser().username : "";
        return "TextNote:" + "\n" + getTitle() + "\n" + getCreatedDate() + "\nContent: " + content + userInfo;
    }
}
