package parkingapp;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores user accounts in a CSV file (username,salt,hash).
 * Passwords are never saved as plain text: each one is salted and hashed with SHA-256.
 */
class UserAccounts {

    public static final String DEFAULT_USER = "admin";
    public static final String DEFAULT_PASSWORD = "admin123";

    private final File file;

    public UserAccounts(File file) {
        this.file = file;
    }

    private static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private static byte[] fromHex(String hex) {
        byte[] out = new byte[hex.length() / 2];
        for (int i = 0; i < out.length; i++) {
            out[i] = (byte) Integer.parseInt(hex.substring(2 * i, 2 * i + 2), 16);
        }
        return out;
    }

    private static byte[] hash(String saltHex, char[] password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(fromHex(saltHex));
            md.update(new String(password).getBytes(StandardCharsets.UTF_8));
            return md.digest();
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException(ex);
        }
    }

    private List<String[]> readAll() throws IOException {
        List<String[]> rows = new ArrayList<String[]>();
        if (!file.exists()) {
            return rows;
        }
        for (String line : Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)) {
            String[] f = line.split(",");
            if (f.length == 3) {
                rows.add(f);
            }
        }
        return rows;
    }

    private void writeAll(List<String[]> rows) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (String[] r : rows) {
            sb.append(r[0]).append(",").append(r[1]).append(",").append(r[2]).append("\n");
        }
        Files.write(file.toPath(), sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    public boolean userExists(String username) throws IOException {
        for (String[] r : readAll()) {
            if (r[0].equalsIgnoreCase(username.trim())) {
                return true;
            }
        }
        return false;
    }

    // Adds an account. Returns false if the username is empty, has a comma, or is taken.
    public boolean addUser(String username, char[] password) throws IOException {
        String name = username == null ? "" : username.trim();
        if (name.isEmpty() || name.contains(",") || password == null || password.length == 0) {
            return false;
        }
        if (userExists(name)) {
            return false;
        }
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        String saltHex = toHex(salt);
        List<String[]> rows = readAll();
        rows.add(new String[]{name, saltHex, toHex(hash(saltHex, password))});
        writeAll(rows);
        return true;
    }

    // Creates the file with the default admin account the first time the program runs.
    public void ensureDefaultAdmin() throws IOException {
        if (readAll().isEmpty()) {
            addUser(DEFAULT_USER, DEFAULT_PASSWORD.toCharArray());
        }
    }

    public boolean authenticate(String username, char[] password) throws IOException {
        if (username == null || password == null) {
            return false;
        }
        for (String[] r : readAll()) {
            if (r[0].equalsIgnoreCase(username.trim())) {
                return MessageDigest.isEqual(fromHex(r[2]), hash(r[1], password));
            }
        }
        return false;
    }

    // Returns the username exactly as it was saved (for example "admin").
    public String savedName(String username) throws IOException {
        for (String[] r : readAll()) {
            if (r[0].equalsIgnoreCase(username.trim())) {
                return r[0];
            }
        }
        return username;
    }
}
