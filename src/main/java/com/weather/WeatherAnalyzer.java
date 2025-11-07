package com.weather;

import java.util.List;

public class WeatherAnalyzer {
    
    /**
     * Средняя температура за несколько дней
     * @param forecasts список прогнозов 
     * @return средняя температура
     */
    public static double calculateAverageTemperature(List<Forecast> forecasts) {
        if (forecasts == null || forecasts.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;
        for (Forecast forecast : forecasts) {
            if (forecast.getParts() != null &&
                forecast.getParts().getDay() != null &&
                forecast.getParts().getDay().getTempAvg() != null) {
                
                    sum += forecast.getParts().getDay().getTempAvg();
                    count++;
                }
        }

        return count > 0 ? sum / count : 0.0;
    }

    /**
     * вывод информации
     * @param response ответ от API
     */
    public static void printWeatherInfo(WeatherResponse response) {
        System.out.println("\n=============================================");
        System.out.println("          ИНФОРМАЦИЯ О ТЕКУЩЕЙ ПОГОДЕ");
        System.out.println("=============================================");

        if (response.getFact() != null) {
            System.out.println("Текущая температура: " + response.getFact().getTemp() + "°C");
            System.out.println("Ощущается как: " + response.getFact().getFeelsLike() + "°C");
            System.out.println("Условия: " + response.getFact().getCondition());
        }
        
        System.out.println("\n=============================================");
        System.out.println("        СРЕДНЯЯ ТЕМПЕРАТУРА ПО ПРОГНОЗУ");
        System.out.println("=============================================");

        if (response.getForecasts() != null) {
            double avgTemp = calculateAverageTemperature(response.getForecasts());
            System.out.println("Средняя температура: " + String.format("%.2f", avgTemp) + "°C");
            System.out.println("Прогноз на " + response.getForecasts().size() + " суток");
        }
        System.out.println("=============================================\n");
    }
}
