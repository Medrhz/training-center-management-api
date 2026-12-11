package com.example.trainingcentermanagement.common.api.error;

import java.util.Map;

public record ApiErrorResponse(int status, String message, Map<String, String> errors) {
}
