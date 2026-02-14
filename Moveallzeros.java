package Data_Structure;

import java.util.Arrays;

public class Moveallzeros {

    public static void main(StringExample[] args) {

        int arr[] = {0, 2, 3, 0, 4, 0, 5, 6};

        int index = 0;

        // Move non-zero elements forward
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill remaining positions with 0
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        System.out.println("Zeros moved array: " + Arrays.toString(arr));
    }
}
