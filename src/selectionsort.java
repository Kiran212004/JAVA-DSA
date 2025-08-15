
import java.util.Arrays;

public class selectionsort {
    public static void main(String[] args) {
        int[] arr = { 4, 3, 1, 2, 5 };
        selection(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static int max(int[] arr, int start, int end) {
        int maxi = start;
        for (int i = start; i <= end; i++) {
            if (arr[i] > arr[maxi]) {
                maxi = i;
            }
        }
        return maxi;
    }

    public static void selection(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - i - 1;
            int maxindex = max(arr, 0, last);
            swap(arr, maxindex, last);

        }
    }

    public static void swap(int[] arr, int first, int last) {
        int temp = arr[first];
        arr[first] = arr[last];
        arr[last] = temp;
    }
}
