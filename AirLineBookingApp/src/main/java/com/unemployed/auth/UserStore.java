package com.unemployed.auth;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class UserStore {
    private final Map<String, User> users = new HashMap<>();
    private final Path dataDir;

    public UserStore(Path dataDir) {
        this.dataDir = dataDir;
        try {
            if (!Files.exists(dataDir)) Files.createDirectories(dataDir);
            Path usersFile = dataDir.resolve("users.csv");
            if (!Files.exists(usersFile)) {
                // create a default user
                String defaultCsv = "username,password\nuser1,pass1\nadmin,admin\n";
                Files.writeString(usersFile, defaultCsv, StandardOpenOption.CREATE_NEW);
            }
            loadFromFile(usersFile);
        } catch (IOException e) {
            // fallback: try loading resource bundled with jar
            try (InputStream in = getClass().getResourceAsStream("/data/users.csv")) {
                if (in != null) {
                    try (BufferedReader br = new BufferedReader(new InputStreamReader(in))) {
                        br.lines().skip(1).forEach(this::addFromLine);
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private void loadFromFile(Path usersFile) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(usersFile)) {
            br.lines().skip(1).forEach(this::addFromLine);
        }
    }

    private void addFromLine(String line) {
        if (line == null || line.isBlank()) return;
        String[] parts = line.split(",", 2);
        if (parts.length == 2) {
            String u = parts[0].trim();
            String p = parts[1].trim();
            users.put(u, new User(u, p));
        }
    }

    public boolean validate(String username, String password) {
        if (username == null || password == null) return false;
        User u = users.get(username);
        return u != null && u.getPassword().equals(password);
    }

    public User getUser(String username) {
        return users.get(username);
    }

    public void addUser(String username, String password) throws IOException {
        if (users.containsKey(username)) return;
        users.put(username, new User(username, password));
        Path usersFile = dataDir.resolve("users.csv");
        String line = username + "," + password + System.lineSeparator();
        Files.writeString(usersFile, line, StandardOpenOption.APPEND, StandardOpenOption.CREATE);
    }
}

