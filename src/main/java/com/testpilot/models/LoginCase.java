package com.testpilot.models;

/** One data-driven login scenario (loaded from JSON by Jackson). */
public record LoginCase(String caseName, String username, String password, String expectedError) { }
