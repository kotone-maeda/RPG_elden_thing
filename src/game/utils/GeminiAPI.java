package game.utils;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class GeminiAPI {
    private static String REQUEST_URL;

    static {
        try {
            Properties properties = new Properties();
            // Load the config file from the class's resources
            InputStream input = GeminiAPI.class.getResourceAsStream("api_config.properties");
            properties.load(input);
            String apiKey = properties.getProperty("gemini.api.key");
            String baseUrl = properties.getProperty("gemini.api.url");
            REQUEST_URL = baseUrl + apiKey;
        } catch (Exception e) {
            System.err.println("Error loading API configuration: " + e.getMessage());
            REQUEST_URL = "";
        }
    }

    public static String call(String prompt) {
        String result;
        try {
            URL url = new URL(REQUEST_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; utf-8");
            connection.setRequestProperty("Accept", "application/json");
            connection.setDoOutput(true);

            String jsonInputString = "{\"contents\": [{\"parts\": [{\"text\": \"" + prompt + "\"}]}], \"generationConfig\": {\"temperature\": 1}}";

            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            // Uncomment this code to check if connection is successful (return code 200 if successful)
//            int code = connection.getResponseCode();
//            System.out.println("Response Code: " + code);

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String responseLine;
                result = "";
                while ((responseLine = br.readLine()) != null) {
                    if (responseLine.trim().startsWith("\"text\": ")) {
                        result = responseLine.trim().substring(9, responseLine.trim().length() - 1);
                    }
                }
            }
        } catch (Exception e) {
            return "I am sorry, I cannot help you with that. Gemini offline at the moment.";
        }
        if (result == null || result.isEmpty()) {
            result = "I am sorry, I cannot help you with that.";
        }
        return result;
    }

    public static int getItemPrice(String itemName) {
        String prompt = "What is the price of a " + itemName + " in a fantasy game? Base your answer solely on the makeup of the materials. Respond with just a number.";
        System.out.println(prompt);
        String response = call(prompt);
        System.out.println(response);
        try {
            // Extract the first number from the response
            String numberStr = response.replaceAll("[^0-9]", "");
            if (!numberStr.isEmpty()) {
                return Integer.parseInt(numberStr);
            }
        } catch (NumberFormatException e) {
            System.err.println("Error parsing price from Gemini response: " + e.getMessage());
        }
        // Default price if API call fails or returns invalid response
        return 100;
    }
} 