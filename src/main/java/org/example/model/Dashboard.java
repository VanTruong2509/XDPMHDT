package org.example.model;

public class Dashboard {
    private String reportName;
    private String summary;

    public Dashboard(String reportName, String summary) {
        this.reportName = reportName;
        this.summary = summary;
    }

    public String getReportName() {
        return reportName;
    }

    public String getSummary() {
        return summary;
    }

    @Override
    public String toString() {
        return "Dashboard{" +
                "reportName='" + reportName + '\'' +
                ", summary='" + summary + '\'' +
                '}';
    }
}
