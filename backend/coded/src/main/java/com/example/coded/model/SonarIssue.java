package com.example.coded.model;

public class SonarIssue {
    private String key;
    private String component;
    private String project;
    private String rule;
    private String severity;
    private String type;
    private String message;
    private Integer line;


    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getComponent() { return component; }
    public void setComponent(String component) { this.component = component; }
    public String getProject() { return project; }
    public void setProject(String project) { this.project = project; }
    public String getRule() { return rule; }
    public void setRule(String rule) { this.rule = rule; }
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Integer getLine() { return line; }
    public void setLine(Integer line) { this.line = line; }
}
