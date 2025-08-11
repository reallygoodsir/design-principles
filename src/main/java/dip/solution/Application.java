package dip.solution;

public class Application {
    private Database database;

    public Application(Database database) {
        this.database = database; // injected via constructor
    }

    public void start() {
        database.connect();
    }
}
