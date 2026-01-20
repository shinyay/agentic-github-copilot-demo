package com.acme.orderguard.api.dto;

public class ErrorDetail {
    private String field;
    private String issue;
    private String value;

    public ErrorDetail() {}
    public ErrorDetail(String field, String issue, String value) {
        this.field = field;
        this.issue = issue;
        this.value = value;
    }

    public String getField() { return field; }
    public void setField(String field) { this.field = field; }

    public String getIssue() { return issue; }
    public void setIssue(String issue) { this.issue = issue; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
