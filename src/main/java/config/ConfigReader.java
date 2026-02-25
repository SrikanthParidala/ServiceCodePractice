package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop = new Properties();

    static {
        try {
            String env = System.getProperty("env", "dev");
            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config/" + env + ".properties");
            if (input == null) {
                throw new RuntimeException("Config file not found");
            }
            prop.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to Load Config File");
        }
    }


    public static String getBaseUrl() {
        return prop.getProperty("baseUrl");

    }

    public static String getTenantID() {
        return prop.getProperty("tenantId");
    }

    public static String getTimeZone() {
        return prop.getProperty("timezone");
    }

    public static String getContentType() {
        return prop.getProperty("Content-Type");
    }
    public static String getAuthorization(){
        return prop.getProperty("Authorization");
    }
}
