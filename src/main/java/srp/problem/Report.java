package srp.problem;

public class Report {

    private String content;

    public Report(String content) {
        this.content = content;
    }

    // 1. Business logic
    public String getContent() {
        return content;
    }

    // 2. Formatting logic
    public String formatHTML() {
        return "<html><body>" + content + "</body></html>";
    }

    // 3. Saving to file
    public void saveToFile(String filename) {
        try (java.io.FileWriter writer = new java.io.FileWriter(filename)) {
            writer.write(content);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
