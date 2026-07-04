public class Main {

    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {
            System.out.println(getOutput(i));
        }

    }

    public static String getOutput(int number) {

        if (number % 3 == 0 && number % 5 == 0) {
            return number + " fizzbuzz";
        }

        if (number % 3 == 0) {
            return number + " fizz";
        }

        if (number % 5 == 0) {
            return number + " buzz";
        }

        return String.valueOf(number);
    }
}