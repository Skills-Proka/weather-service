package com.weather;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ForecastParts {
    @JsonProperty("day")
    private DayForecast day;

    public DayForecast getDay() {
        return day;
    }

    public void setDay(DayForecast day) {
        this.day = day;
    }
}
