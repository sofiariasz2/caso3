package caso3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Config {
    public static Map<String, Integer> read(String path) throws IOException {
        Map<String, Integer> cfg = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = line.split("=", 2);
                cfg.put(parts[0].trim(), Integer.parseInt(parts[1].trim()));
            }
        }
        return cfg;
    }
}


