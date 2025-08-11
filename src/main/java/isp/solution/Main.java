package isp.solution;

public class Main {
    public static void main(String[] args) {
        Workable robot = new RobotWorker();
        robot.work();

        HumanWorker human = new HumanWorker();
        human.work();
        human.eat();
        human.sleep();
    }
}
