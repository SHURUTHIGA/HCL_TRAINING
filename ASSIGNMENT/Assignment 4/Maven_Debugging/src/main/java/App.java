public class App {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        int[] marks = {80, 90, 70};

        System.out.println("Average = " + calculator.average(marks));
    }
}