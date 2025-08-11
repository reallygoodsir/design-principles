package srp.solution.format;

import srp.solution.models.Report;

public class JsonReportFormatter implements ReportFormatter {
    @Override
    public String format(final Report report) {
        return "{ \"report\": \"" + escapeJson(report.getContent()) + "\" }";
    }

    private String escapeJson(String input) {
        return input
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
