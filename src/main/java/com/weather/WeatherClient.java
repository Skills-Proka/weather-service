package com.weather;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Locale;

public class WeatherClient {
    private static final String API_URL = "https://api.weather.yandex.ru/v2/forecast";
    private final String apiKey;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public WeatherClient(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Получает погодные данные 
     * @param latitude широта
     * @param longitude долгота
     * @param limit количество суток 
     * @return WeatherResponse объект с данными погоды
     * @throws Exception  ошибка при запросе
     */
    public WeatherResponse getWeather(double latitude, double longitude, int limit) throws Exception {
        String url = String.format(Locale.US, "%s?lat=%.2f&lon=%.2f&limit=%d", 
            API_URL, latitude, longitude, limit);

        System.out.println("DEBUG: URL запроса: " + url);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .header("X-Yandex-Weather-Key", apiKey)
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, 
                HttpResponse.BodyHandlers.ofString());

        System.out.println("DEBUG: Статус ответа: " + response.statusCode());

        if (response.statusCode() != 200) {
            throw new RuntimeException("API Error: " + response.statusCode() + 
                    " - " + response.body());
        }

        WeatherResponse weatherResponse = objectMapper.readValue(
                response.body(), WeatherResponse.class);

        return weatherResponse;
    }

    /**
     *  ответ от API
     * @param latitude широта
     * @param longitude долгота
     * @param limit количество суток
     * @return полный ответом
     * @throws Exception ошибка при запросе
     */
    public String getWeatherJson(double latitude, double longitude, int limit) throws Exception {
        String url = String.format(Locale.US, "%s?lat=%.2f&lon=%.2f&limit=%d", 
            API_URL, latitude, longitude, limit);
        System.out.println("DEBUG: URL запроса: " + url);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .header("X-Yandex-Weather-Key", apiKey)
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, 
                HttpResponse.BodyHandlers.ofString());
        System.out.println("DEBUG: Статус ответа: " + response.statusCode());

        if (response.statusCode() != 200) {
            throw new RuntimeException("API Error: " + response.statusCode() + 
                    " - " + response.body());
        }

        Object jsonObject = objectMapper.readValue(response.body(), Object.class);
        return objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(jsonObject);
    }
}
