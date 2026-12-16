import java.util.*;

public class Main {

    public static void main(String[] args) {

        Student s = new Student(101, "Rahul", 95);

        System.out.println(s);

        Shape shape = new Circle(10);

        if (shape instanceof Circle c) {
            System.out.println("Circle Radius = " + c.radius);
        }

        String report = """
                Java 21 Features
                Records
                Sealed Classes
                Pattern Matching
                """;

        System.out.println(report);

        var list = List.of("Java", "Python", "C++");
        System.out.println(list);

        System.out.println("   ".isBlank());

        System.out.println("Java".repeat(3));

        "One\nTwo\nThree".lines().forEach(System.out::println);
    }
}