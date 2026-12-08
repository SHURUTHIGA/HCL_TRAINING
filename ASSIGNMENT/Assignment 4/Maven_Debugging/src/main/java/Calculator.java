public class Calculator {

    public int divide(int a, int b) {
        return a / b;
    }

    public int average(int[] numbers) {

        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        return sum / numbers.length;
    }

}