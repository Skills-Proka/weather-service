package com.weather;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Forecast {
    @JsonProperty("parts")
    private ForecastParts parts;

    public ForecastParts getParts() {
        return parts;
    }

    public void setParts(ForecastParts parts) {
        this.parts = parts;
    }
}
