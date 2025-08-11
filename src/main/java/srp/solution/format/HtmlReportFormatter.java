package srp.solution.format;

import srp.solution.models.Report;

public class HtmlReportFormatter implements ReportFormatter {
    @Override
    public String format(final Report report) {
        return "<html><body>" + report.getContent() + "</body></html>";

    }
}
