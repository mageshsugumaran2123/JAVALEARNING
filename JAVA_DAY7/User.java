class User {

    String username;
    private String password;

    int attempts = 0;

    static final int MAX_ATTEMPTS;

    static {

        MAX_ATTEMPTS = 3;

        System.out.println("Security Policy Loaded");
    }

    User(String username, String password) {

        this.username = username;
        this.password = password;
    }

    static boolean isEligible(User user) {

        return user.attempts < MAX_ATTEMPTS;
    }

    void login(String enteredPassword) {

        if (!isEligible(this)) {

            System.out.println(
                username + " Account Locked"
            );

            return;
        }

        if (password.equals(enteredPassword)) {

            System.out.println(
                username + " Login Successful"
            );

            attempts = 0;
        }
        else {

            attempts++;

            System.out.println(
                username + " Incorrect Password"
            );

            System.out.println(
                "Attempts Remaining: " +
                (MAX_ATTEMPTS - attempts)
            );

            if (attempts >= MAX_ATTEMPTS) {

                System.out.println(
                    username + " Account Locked"
                );
            }
        }
    }

    public static void main(String[] args) {

        User u1 = new User("Magesh", "java123");
        User u2 = new User("Arun", "abc123");
        User u3 = new User("Rahul", "xyz123");

        u1.login("java123");

        u2.login("wrong");
        u2.login("abc123");

        u3.login("wrong1");
        u3.login("wrong2");
        u3.login("wrong3");

        u3.login("xyz123");
    }
}