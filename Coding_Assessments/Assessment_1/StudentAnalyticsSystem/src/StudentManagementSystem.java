import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentManagementSystem {

    public static void main(String[] args) {

        List<Student> students = List.of(

                new Student(101, "Arun", "CSE", 5, 80, 85, 90),
                new Student(102, "Priya", "IT", 5, 75, 78, 82),
                new Student(103, "Rahul", "ECE", 5, 65, 70, 68),
                new Student(104, "Divya", "CSE", 5, 92, 94, 96),
                new Student(105, "Karthik", "EEE", 5, 72, 74, 70),
                new Student(106, "Nisha", "IT", 5, 88, 84, 86),
                new Student(107, "Vijay", "CSE", 5, 55, 60, 58),
                new Student(108, "Sneha", "ECE", 5, 81, 79, 83),
                new Student(109, "Ajay", "EEE", 5, 90, 91, 89),
                new Student(110, "Meena", "CSE", 5, 76, 80, 79)

        );

        System.out.println("===== ALL STUDENTS =====");

        students.forEach(System.out::println);

        Predicate<Student> above75 =
                s -> s.getAverage() > 75;

        System.out.println("\n===== STUDENTS ABOVE 75% =====");

        students.stream()
                .filter(above75)
                .forEach(System.out::println);

        double overallAverage =
                students.stream()
                        .mapToDouble(Student::getAverage)
                        .average()
                        .orElse(0);

        System.out.println("\nOverall Average = " +
                String.format("%.2f", overallAverage));

        Optional<Student> topper =
                students.stream()
                        .max(Comparator.comparing(Student::getTotalMarks));

        topper.ifPresent(student ->
                System.out.println("\nTopper : " + student));

        System.out.println("\n===== GROUP BY DEPARTMENT =====");

        Map<String, List<Student>> deptGroup =
                students.stream()
                        .collect(Collectors.groupingBy(Student::getDepartment));

        deptGroup.forEach((dept, list) -> {

            System.out.println(dept);

            list.forEach(System.out::println);

            System.out.println();
        });

        System.out.println("===== SORTED BY TOTAL MARKS =====");

        students.stream()
                .sorted(Comparator.comparing(Student::getTotalMarks)
                        .reversed())
                .forEach(System.out::println);

        System.out.println("\n===== OPTIONAL EXAMPLE =====");

        Optional<Student> search =
                students.stream()
                        .filter(s -> s.getStudentId() == 999)
                        .findFirst();

        System.out.println(
                search.map(Student::toString)
                        .orElse("Student Record Not Found")
        );

        CompletableFuture<Void> report =
                CompletableFuture.runAsync(() -> {

                    System.out.println("\n===== DEPARTMENT PERFORMANCE REPORT =====");

                    deptGroup.forEach((dept, list) -> {

                        double avg =
                                list.stream()
                                        .mapToDouble(Student::getAverage)
                                        .average()
                                        .orElse(0);

                        System.out.println(
                                dept +
                                        " -> Students : " +
                                        list.size() +
                                        ", Average : " +
                                        String.format("%.2f", avg)
                        );
                    });

                });

        report.join();

        System.out.println("\nPerformance Report Generated Successfully.");
    }
}