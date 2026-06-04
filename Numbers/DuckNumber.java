public class DuckNumber {
    public static void main(String[] args) {

        int num = 1023;

        boolean duck = false;

        while (num != 0) {

            int digit = num % 10;

            if (digit == 0) {
                duck = true;
                break;
            }

            num = num / 10;
        }

        if (duck) {
            System.out.println("Duck Number");
        } else {
            System.out.println("Not a Duck Number");
        }
    }
}