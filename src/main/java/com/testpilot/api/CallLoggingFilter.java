package com.testpilot.api;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** One log line per call; the response body is logged too when the call failed (HTTP 4xx/5xx). */
public final class CallLoggingFilter implements Filter {
    private static final Logger log = LogManager.getLogger(CallLoggingFilter.class);

    @Override
    public Response filter(FilterableRequestSpecification request, FilterableResponseSpecification response,
                           FilterContext context) {
        Response result = context.next(request, response);
        log.info("{} {} -> {} in {} ms", request.getMethod(), request.getURI(), result.statusCode(), result.time());
        if (result.statusCode() >= 400) {
            log.warn("Response body: {}", result.asString());
        }
        return result;
    }
}
