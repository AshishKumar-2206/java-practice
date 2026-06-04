public class RepeatedElements {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 3, 2};

        for (int i = 0; i < arr.length; i++) {

            boolean repeated = false;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    repeated = true;
                    break;
                }
            }

            if (repeated) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}