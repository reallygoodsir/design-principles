package dip.problem;

public class Application {
    private MySQLDatabase database;

    public Application() {
        this.database = new MySQLDatabase(); // tightly coupled
    }

    public void start() {
        database.connect();
    }
}
