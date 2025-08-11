package isp.problem;

public class RobotWorker implements Worker {
    public void work() {
        System.out.println("Robot is working...");
    }

    public void eat() {
        // Not applicable
        throw new UnsupportedOperationException("Robot can't eat");
    }

    public void sleep() {
        // Not applicable
        throw new UnsupportedOperationException("Robot doesn't sleep");
    }
}
