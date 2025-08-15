import java.util.*;

public class recbub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 5, 4, 3, 0, 8 };
        // int m=arr.length-1;
        // int n=0;
        // bubblesort(arr,m,n);
        selection(arr, arr.length, 0, 0);
        System.out.println(Arrays.toString(arr));
    }

    public static void bubblesort(int[] arr, int r, int c) {
        if (r == 0) {
            return;

        }
        if (c < r) {
            if (arr[c] > arr[c + 1]) {
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }
            bubblesort(arr, r, c + 1);
        } else {
            bubblesort(arr, r - 1, 0);
        }
    }

    // selection sort using recursion

    public static void selection(int[] arr, int r, int c, int max) {
        if (r == 0) {
            return;
        }
        if (c < r) {
            if (arr[c] > arr[max]) {
                selection(arr, r, c + 1, c);
            } else {
                selection(arr, r, c + 1, max);
            }
        } else {
            int temp = arr[max];
            arr[max] = arr[r - 1];
            arr[r - 1] = temp;
            selection(arr, r - 1, 0, 0);
        }
    }
}
