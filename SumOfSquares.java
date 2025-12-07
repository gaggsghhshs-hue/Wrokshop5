public class SumOfSquares {
    public static void main(String[] args) {

        int i = 1;
        int sum = 0;

        do {
            sum = sum + (i * i);
            i++;
        } while (i <= 10);

        System.out.println("Sum of squares of first 10 natural numbers = " + sum);
    }
}

