package parkingapp;

import java.io.File;

/**
 * Plain-Java console check for UserAccounts (no JUnit needed).
 *
 * Compile: javac -d out parkingApp/src/parkingapp/UserAccounts.java parkingApp/test/parkingapp/AuthCheck.java
 * Run:     java -cp out parkingapp.AuthCheck
 */
public class AuthCheck {

    private static int failures = 0;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) {
            failures++;
        }
    }

    public static void main(String[] args) throws Exception {
        File file = File.createTempFile("users", ".csv");
        file.delete();
        file.deleteOnExit();
        UserAccounts users = new UserAccounts(file);

        check("no accounts before the first run", !users.authenticate("admin", "admin123".toCharArray()));
        users.ensureDefaultAdmin();
        check("default admin can log in", users.authenticate("admin", "admin123".toCharArray()));
        check("username is not case sensitive", users.authenticate("ADMIN", "admin123".toCharArray()));
        check("wrong password is rejected", !users.authenticate("admin", "wrong".toCharArray()));
        check("password is case sensitive", !users.authenticate("admin", "ADMIN123".toCharArray()));
        check("unknown user is rejected", !users.authenticate("nobody", "admin123".toCharArray()));
        check("empty password is rejected", !users.authenticate("admin", new char[0]));

        users.ensureDefaultAdmin();
        check("ensureDefaultAdmin does not add a second admin", users.userExists("admin")
                && !users.addUser("admin", "x".toCharArray()));

        check("new user can be added", users.addUser("kayl", "my pass, 1".toCharArray()));
        check("new user can log in (password with space and comma)",
                users.authenticate("kayl", "my pass, 1".toCharArray()));
        check("usernames with a comma are refused", !users.addUser("a,b", "x".toCharArray()));
        check("empty username is refused", !users.addUser("  ", "x".toCharArray()));

        String saved = new String(java.nio.file.Files.readAllBytes(file.toPath()), "UTF-8");
        check("file does not contain a plain-text password",
                !saved.contains("admin123") && !saved.contains("my pass"));

        UserAccounts other = new UserAccounts(file);
        check("accounts are still there when the file is read again",
                other.authenticate("kayl", "my pass, 1".toCharArray()));

        System.out.println(failures == 0 ? "ALL CHECKS PASSED" : failures + " CHECK(S) FAILED");
        System.exit(failures == 0 ? 0 : 1);
    }
}
