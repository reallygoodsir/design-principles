package srp.solution.app;

import srp.solution.dao.DbReportSaver;
import srp.solution.dao.FileReportSaver;
import srp.solution.dao.ReportSaver;
import srp.solution.format.HtmlReportFormatter;
import srp.solution.format.JsonReportFormatter;
import srp.solution.format.ReportFormatter;
import srp.solution.models.Report;

public class App {
    public static void main(String[] args) {
        Report report = new Report("This is my report");

        ReportFormatter htmlFormatter = new HtmlReportFormatter();
        String html = htmlFormatter.format(report);
        System.out.println(html);

        ReportFormatter jsonFormatter = new JsonReportFormatter();
        String json = jsonFormatter.format(report);
        System.out.println(json);

        ReportSaver fileReportSaver = new FileReportSaver();
        fileReportSaver.save(report);
        
        ReportSaver dbReportSaver = new DbReportSaver();
        dbReportSaver.save(report);
    }
}
