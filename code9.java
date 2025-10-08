import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface TrackExecution {}

class Task {
    @TrackExecution
    void task1() {
        System.out.println("Running task1");
    }

    @TrackExecution
    void task2() {
        System.out.println("Running task2");
    }

    public static void main(String[] args) throws Exception {
        Task t = new Task();
        Method[] methods = t.getClass().getDeclaredMethods();
        for (Method m : methods) {
            if (m.isAnnotationPresent(TrackExecution.class))
                System.out.println("Tracked: " + m.getName());
        }
    }
}
