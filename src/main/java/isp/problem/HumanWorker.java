package isp.problem;

public class HumanWorker implements Worker {
    public void work() {
        System.out.println("Human is working...");
    }

    public void eat() {
        System.out.println("Human is eating...");
    }

    public void sleep() {
        System.out.println("Human is sleeping...");
    }
}
