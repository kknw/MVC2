package controller;

import model.User;
import repository.UserRepository;

public class AuthController {
    private final UserRepository userRepo = new UserRepository();
    private User current;
    private String lastError = "";

    public boolean login(String username, String password) {
        String uIn = username == null ? "" : username.trim();
        String pIn = password == null ? "" : password.trim();

        User u = userRepo.findByUsername(uIn);
        if (u == null) { lastError = "Username not found"; return false; }

        String stored = u.password == null ? "" : u.password.trim();
        if (!stored.equals(pIn)) { lastError = "Incorrect password"; return false; }

        current = u;
        lastError = "";
        return true;
    }

    public User getCurrentUser() { return current; }
    public void logout() { current = null; }
    public String getLastError() { return lastError; }
}
