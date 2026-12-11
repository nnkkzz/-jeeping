package ru.sfedu.anaskuzmi.config;

import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class YamlUtil {
    private final Map<String, Object> data;
    public YamlUtil(String fileName) {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new IllegalArgumentException(
                        "Configuration file not found: " + fileName);
            }

            Yaml yaml = new Yaml(new SafeConstructor(new LoaderOptions()));
            data = yaml.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Error reading YAML file", e);
        }
    }
    public String getString(String key) {
        return String.valueOf(data.get(key));
    }
    public int getInt(String section, String key) {
        Map<String, Object> values =
                (Map<String, Object>) data.get(section);
        return Integer.parseInt(values.get(key).toString());
    }
    public List<String> getList(String key) {
        return (List<String>) data.get(key);
    }
   
    public String getString(String section, String key) {
        Map<String, Object> values = (Map<String, Object>) data.get(section);
        return values.get(key).toString();
    }
    public Map<Integer, String> getMap(String key) {
        Map<Integer, String> result = new HashMap<>();
        Object object = data.get(key);
        if (!(object instanceof Map)) {
            return result;
        }
        Map<?, ?> values = (Map<?, ?>) object;
        for (Map.Entry<?, ?> entry : values.entrySet()) {
            Integer monthNumber = Integer.parseInt(entry.getKey().toString());
            String monthName = entry.getValue().toString();
            result.put(monthNumber, monthName);
        }
        return result;
    }
}