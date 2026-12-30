abstract class RobotModule {

    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    abstract void initialize();

    abstract void execute();

    void identify() {
        System.out.println("Module ID: " + moduleId);
    }
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Navigation initialized");
    }

    @Override
    void execute() {
        System.out.println("Finding path");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Camera initialized");
    }

    @Override
    void execute() {
        System.out.println("Detecting objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void initialize() {
        System.out.println("Sensors initialized");
    }

    @Override
    void execute() {
        System.out.println("Avoiding obstacles");
    }
}

public class autonomous {
    public static void main(String[] args) {

        RobotModule[] modules = {
            new Navigation(101),
            new ObjectDetection(102),
            new ObstacleAvoidance(103)
        };

        for (RobotModule r : modules) {
            r.identify();
            r.initialize();
            r.execute();
        }
    }
}