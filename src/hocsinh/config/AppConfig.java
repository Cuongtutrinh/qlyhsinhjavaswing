package hocsinh.config;

/**
 * Đọc cấu hình từ biến môi trường để không lưu thông tin bí mật trong mã nguồn.
 */
public final class AppConfig {

    private static final String DEFAULT_DB_URL =
            "jdbc:sqlserver://localhost:1433;databaseName=db_qlhs;trustServerCertificate=true";

    private AppConfig() {
    }

    public static String dbUrl() {
        return get("QLHS_DB_URL", DEFAULT_DB_URL);
    }

    public static String dbUser() {
        return get("QLHS_DB_USER", "sa");
    }

    public static String dbPassword() {
        return required("QLHS_DB_PASSWORD");
    }

    public static String mailUser() {
        return required("QLHS_MAIL_USER");
    }

    public static String mailPassword() {
        return required("QLHS_MAIL_APP_PASSWORD");
    }

    private static String get(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }

    private static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Thiếu biến môi trường " + name);
        }
        return value;
    }
}
