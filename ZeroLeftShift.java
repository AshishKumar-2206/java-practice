public class ZeroLeftShift {
    public static void main(String[] args) {

        int[] arr = {2, 0, 5, 3, 1, 0, 3, 1};

        int[] result = new int[arr.length];

        int index = arr.length - 1;

        for (int i = arr.length - 1; i >= 0; i--) {

            if (arr[i] != 0) {
                result[index--] = arr[i];
            }
        }

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}