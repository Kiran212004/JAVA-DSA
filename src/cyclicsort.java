
import java.util.Arrays;

public class cyclicsort {
    public static void main(String[] args) {
        int[] arr={0,2,4,5,1,3};
        cyclic(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void cyclic(int[] arr){
        int i=0;
        
        while(i<arr.length){
            int correct=arr[i];
            if(arr[i]!=arr[correct]){
                swap(arr,i,correct);
            }
            else{
                i++;
            }
        }
    }
    public static void swap(int[] arr,int first,int last){
        int temp=arr[first];
        arr[first]=arr[last];
        arr[last]=temp;
    }
}
