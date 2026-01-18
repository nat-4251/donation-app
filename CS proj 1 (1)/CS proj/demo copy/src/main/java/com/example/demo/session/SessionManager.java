package com.example.demo.session;

import com.example.demo.userclasses.User;
import java.util.concurrent.ConcurrentHashMap;

public class SessionManager {
    private static ConcurrentHashMap<String, User> sessions = new ConcurrentHashMap<>();

    public static void saveUserSession(String username, User user) {
        sessions.put(username, user);
    }

    public static User getUserSession(String username) {
        return sessions.get(username);
    }

    public static void removeUserSession(String username) {
        sessions.remove(username);
    }
}
