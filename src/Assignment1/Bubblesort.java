package Assignment1;
import java.util.*;
public class Bubblesort {
    public static void main(String[] args) {
        int[] a = {42, 17, 35, 8, 36};
        int n = a.length;
        for (int pass = 1; pass < n; pass++) {
           boolean swapped = false;
            for (int i = 0; i < n - pass; i++) {
                if (a[i] > a[i + 1]) {
                    // Swap elements
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;

                    swapped = true;
                }
            }
            System.out.println("Pass " + pass + ": "
                               + Arrays.toString(a));
            // Stop if no swapping happens
            if (!swapped) {
                break;
            }
        }
    }
}


