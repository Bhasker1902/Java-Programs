abstract class RobotModule {
    final int moduleId;
    RobotModule(int id) {
        moduleId = id;
    }
    void initialize() {
        System.out.println("Module Initialized");
        System.out.println("Module ID: " + moduleId);
    }
    abstract void execute();
}
class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }
    void execute() {
        System.out.println("Robot Navigation Started");
    }
}
class ObjectDetection extends RobotModule {
    ObjectDetection(int id) {
        super(id);
    }
    void execute() {
        System.out.println("Object Detection Started");
    }
}
class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(int id) {
        super(id);
    }
    void execute() {
        System.out.println("Obstacle Avoidance Started");
    }
}
public class Robot {
    public static void main(String[] args) {
        RobotModule r1 = new Navigation(101);
        r1.initialize();
        r1.execute();
        System.out.println();
        RobotModule r2 = new ObjectDetection(102);
        r2.initialize();
        r2.execute();
        System.out.println();
        RobotModule r3 = new ObstacleAvoidance(103);
        r3.initialize();
        r3.execute();
    }
}
