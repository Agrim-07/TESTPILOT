package com.testpilot.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** Success carries a token; failure carries a reason (the API signals failure in the body). */
@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthResponse(String token, String reason) { }
