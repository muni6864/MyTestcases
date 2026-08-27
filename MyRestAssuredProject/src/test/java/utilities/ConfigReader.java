
package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private final Properties properties = new Properties();

    public ConfigReader() {
        try (InputStream inputStream =
                     ConfigReader.class.getResourceAsStream("/config.properties")) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "config.properties was not found in src/test/resources");
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load config.properties", e);
        }
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Missing or empty property: " + key);
        }

        return value.trim();
    }

    public int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }
}
