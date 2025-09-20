package model;

public class User {
    public String username;
    public String password; // plain text for simplicity

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
