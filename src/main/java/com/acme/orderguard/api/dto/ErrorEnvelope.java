package com.acme.orderguard.api.dto;

import java.util.List;

public class ErrorEnvelope {
    private String traceId;
    private ErrorBody error;

    public static ErrorEnvelope simple(String traceId, String code, String message) {
        ErrorEnvelope env = new ErrorEnvelope();
        env.traceId = traceId;
        env.error = new ErrorBody(code, message, List.of());
        return env;
    }

    public static ErrorEnvelope of(String traceId, String code, String message, List<ErrorDetail> details) {
        ErrorEnvelope env = new ErrorEnvelope();
        env.traceId = traceId;
        env.error = new ErrorBody(code, message, details);
        return env;
    }

    public String getTraceId() { return traceId; }
    public void setTraceId(String traceId) { this.traceId = traceId; }

    public ErrorBody getError() { return error; }
    public void setError(ErrorBody error) { this.error = error; }

    public static class ErrorBody {
        private String code;
        private String message;
        private List<ErrorDetail> details;

        public ErrorBody() {}
        public ErrorBody(String code, String message, List<ErrorDetail> details) {
            this.code = code;
            this.message = message;
            this.details = details;
        }

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }

        public List<ErrorDetail> getDetails() { return details; }
        public void setDetails(List<ErrorDetail> details) { this.details = details; }
    }
}
