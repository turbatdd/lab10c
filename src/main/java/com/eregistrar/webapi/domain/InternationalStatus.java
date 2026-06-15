package com.eregistrar.webapi.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum InternationalStatus {
    YES("Yes"),
    NO("No");

    private final String displayValue;

    InternationalStatus(String displayValue) {
        this.displayValue = displayValue;
    }

    @JsonValue
    public String getDisplayValue() {
        return displayValue;
    }

    @JsonCreator
    public static InternationalStatus fromValue(String value) {
        for (InternationalStatus status : values()) {
            if (status.displayValue.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("isInternational must be 'Yes' or 'No', got: " + value);
    }
}
