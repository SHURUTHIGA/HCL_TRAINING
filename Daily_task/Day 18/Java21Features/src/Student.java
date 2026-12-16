public record Student(int id, String name, double marks) {

    public Student {

        if (id <= 0)
            throw new IllegalArgumentException("Invalid ID");

        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be blank");

        if (marks < 0 || marks > 100)
            throw new IllegalArgumentException("Marks must be between 0 and 100");
    }
}