class AppConfig {

    static String appName;
    static String version;
    static int maxSessions;

    static {

        appName = "KAERION";
        version = "1.0";
        maxSessions = 100;

        System.out.println("Configuration Loaded");
    }

    static void display() {

        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static boolean checkVersion(String inputVersion) {

        return version.equals(inputVersion);
    }

    public static void main(String[] args) {

        AppConfig.display();

        System.out.println(
            "Version 1.0 Supported: " +
            AppConfig.checkVersion("1.0")
        );

        System.out.println(
            "Version 2.0 Supported: " +
            AppConfig.checkVersion("2.0")
        );
    }
}