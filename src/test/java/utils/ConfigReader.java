package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

        public static Properties getProperties() {
            if (properties == null) {
                try {
                    FileInputStream fis =
                            new FileInputStream("src/test/resources/config.properties");
                    properties = new Properties();
                    properties.load(fis);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to load config.properties");
                }
            }
            return properties;
        }
}
