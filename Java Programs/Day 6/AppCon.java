class AppConfig {
    static String appName;
    static String version;
    static int maxSessions;
    static {
        appName = "Student Management System";
        version = "2.0";
        maxSessions = 100;
        System.out.println("Configuration Loaded Successfully");
    }
    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }
    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}
public class AppCon {
    public static void main(String[] args) {
        AppConfig.display();
        AppConfig.checkVersion("2.0");
        AppConfig.checkVersion("3.0");
    }
}
