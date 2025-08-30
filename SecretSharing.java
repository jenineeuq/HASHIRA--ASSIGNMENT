import java.math.BigInteger;
import java.util.*;

public class SecretSharing {
    public static void main(String[] args) {
        // JSON-like input as plain Java text
        String input = """
                {
                    "keys": {
                        "n": 4,
                        "k": 3
                    },
                    "1": {
                        "base": "10",
                        "value": "4"
                    },
                    "2": {
                        "base": "2",
                        "value": "111"
                    },
                    "3": {
                        "base": "10",
                        "value": "12"
                    },
                    "6": {
                        "base": "4",
                        "value": "213"
                    }
                }
                """;

        // Simple parsing without external JSON library
        Map<String, Map<String, String>> data = parseInput(input);

        int n = Integer.parseInt(data.get("keys").get("n"));
        int k = Integer.parseInt(data.get("keys").get("k"));

        System.out.println("n = " + n + ", k = " + k);

        // Convert all values to decimal using BigInteger
        for (String key : data.keySet()) {
            if (key.equals("keys")) continue; // skip meta data
            String baseStr = data.get(key).get("base");
            String valueStr = data.get(key).get("value");

            int base = Integer.parseInt(baseStr);
            BigInteger decimalValue = new BigInteger(valueStr, base);

            System.out.println("Key " + key + " -> Base " + base + ", Value " + valueStr + " -> Decimal " + decimalValue);
        }
    }

    // Very lightweight parser
    private static Map<String, Map<String, String>> parseInput(String input) {
        Map<String, Map<String, String>> result = new HashMap<>();

        input = input.replaceAll("[{}\\s\"]", ""); // remove braces, quotes, whitespace
        String[] parts = input.split(",");

        Map<String, String> current = null;
        String currentKey = null;

        for (String part : parts) {
            if (part.contains(":")) {
                String[] kv = part.split(":");
                if (kv.length < 2) continue;

                String key = kv[0];
                String value = kv[1];

                if (!value.matches("\\d+")) { // new object (keys, 1, 2, etc.)
                    currentKey = key;
                    current = new HashMap<>();
                    result.put(currentKey, current);
                } else {
                    if (current == null) {
                        current = new HashMap<>();
                        result.put(key, current);
                    }
                    current.put(key, value);
                }
            }
        }

        return result;
    }
}
