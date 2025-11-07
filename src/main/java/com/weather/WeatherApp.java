package com.weather;

public class WeatherApp {
    
    private static final String API_KEY = "59e3d4b4-59eb-4300-9d2c-9493a08a02ee";
    private static final double LATITUDE = 51.533;
    private static final double LONGITUDE = 46.035;    
    private static final int LIMIT = 7;

    public static void main(String[] args) {
        try {
            System.out.println("Запуск Weather Service...\n");

            WeatherClient client = new WeatherClient(API_KEY);
            System.out.println("Загружаем данные о погоде для Саратова...");
            System.out.println("Координаты: lat=" + LATITUDE + ", lon=" + LONGITUDE);
            System.out.println("Прогноз на " + LIMIT + " суток\n");

            String jsonResponse = client.getWeatherJson(LATITUDE, LONGITUDE, LIMIT);            
            System.out.println("============================================");
            System.out.println("       ПОЛНЫЙ ОТВЕТ ОТ API (JSON)");
            System.out.println("============================================\n");
            System.out.println(jsonResponse);
            System.out.println("\n============================================\n");

            WeatherResponse response = client.getWeather(LATITUDE, LONGITUDE, LIMIT);
            System.out.println("============================================");
            System.out.println("        ТЕКУЩАЯ ТЕМПЕРАТУРА");
            System.out.println("============================================");
            if (response.getFact() != null && response.getFact().getTemp() != null) {
                System.out.println("Температура: " + response.getFact().getTemp() + "°C");
            } else {
                System.out.println("ОШИБКА: Не удалось получить текущую температуру");
            }
            System.out.println("============================================\n");

            System.out.println("============================================");
            System.out.println("      СРЕДНЯЯ ТЕМПЕРАТУРА ПО ПРОГНОЗУ");
            System.out.println("============================================");
            if (response.getForecasts() != null && !response.getForecasts().isEmpty()) {
                double averageTemp = WeatherAnalyzer.calculateAverageTemperature(
                        response.getForecasts());
                System.out.println("Средняя температура: " + String.format("%.2f", averageTemp) + "°C");
                System.out.println("Количество суток в прогнозе: " + response.getForecasts().size());
            } else {
                System.out.println("ОШИБКА: Не удалось получить прогноз");
            }
            System.out.println("============================================\n");

            System.out.println("✓ Программа завершена успешно!");

        } catch (Exception e) {
            System.err.println("ОШИБКА при выполнении программы:");
            e.printStackTrace();
        }
    }
}
