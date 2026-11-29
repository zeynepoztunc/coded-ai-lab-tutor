package com.example.coded.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

public class SonarIssuesResponse {
    private int total;
    private int p;
    private int ps;
    private Paging paging;
    private int effortTotal;
    private int debtTotal;
    private List<SonarIssue> issues;
    private List<Object> components;  // Assuming you don't need detailed deserialization
    private List<Object> organizations;
    private List<Object> facets;

    // Getters and Setters
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
    public int getP() { return p; }
    public void setP(int p) { this.p = p; }
    public int getPs() { return ps; }
    public void setPs(int ps) { this.ps = ps; }
    public Paging getPaging() { return paging; }
    public void setPaging(Paging paging) { this.paging = paging; }
    public int getEffortTotal() { return effortTotal; }
    public void setEffortTotal(int effortTotal) { this.effortTotal = effortTotal; }
    public int getDebtTotal() { return debtTotal; }
    public void setDebtTotal(int debtTotal) { this.debtTotal = debtTotal; }
    public List<SonarIssue> getIssues() { return issues; }
    public void setIssues(List<SonarIssue> issues) { this.issues = issues; }
    // similar for other fields
}

