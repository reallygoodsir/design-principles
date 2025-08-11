package dip.solution;

public class PostgreSQLDatabase implements Database {
    public void connect() {
        System.out.println("Connected to PostgreSQL database");
    }
}
