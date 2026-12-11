
package ru.sfedu.anaskuzmi.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.HashMap;
import java.util.Map;

public class PropertiesUtil {

	private final Properties properties = new Properties();

	public PropertiesUtil(String fileName) {
		try (InputStream input = getClass().getClassLoader().getResourceAsStream(fileName)) {

			if (input == null) {
				throw new IllegalArgumentException("Configuration file not found: " + fileName);
			}

			properties.load(new java.io.InputStreamReader(input, java.nio.charset.StandardCharsets.UTF_8));

		} catch (IOException e) {
			throw new RuntimeException("Error reading properties file", e);
		}
	}

	public String getString(String key) {
		return properties.getProperty(key);
	}

	public List<String> getList(String key) {
		String value = properties.getProperty(key);

		if (value == null || value.trim().isEmpty()) {
			return List.of();
		}

		return Arrays.asList(value.split("\\s*,\\s*"));
	}

	public int getInt(String key) {
		return Integer.parseInt(properties.getProperty(key));
	}

	public Map<Integer, String> getMap(String key) {
		Map<Integer, String> result = new HashMap<>();
		String value = properties.getProperty(key);
		if (value == null || value.trim().isEmpty()) {
			return result;
		}
		String[] entries = value.split(";");
		for (String entry : entries) {
			String[] parts = entry.split(":", 2);
			result.put(Integer.parseInt(parts[0].trim()), parts[1].trim());
		}
		return result;
	}
}
