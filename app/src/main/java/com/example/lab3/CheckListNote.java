package com.example.lab3;

public class CheckListNote extends Note {
    private String item;

    public CheckListNote(String User, String createdDate, String item) {
        super(User, createdDate);
        this.item = item;
    }

    public CheckListNote() {
        super();
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    @Override
    public void getSummary() {
        System.out.println(getsummary());
    }

    public String getsummary() {
        String userInfo = (getUser() != null) ? "\nUser: " + getUser().username : "";
        return "CheckListNote:" + "\n" + getTitle() + "\n" + getCreatedDate() + "\nItems: " + item + userInfo;
    }
}