
import java.util.*;

public class allocc {
   public static void main(String[] args) {

    int[] arr = {1, 2,3,4,2,6,2};
    findallocc(arr,2,0);
    System.out.println(list);
   } 
   static ArrayList<Integer> list=new ArrayList<>();
   static void findallocc(int[] arr,int target,int index){
    if(index==arr.length){
        return;
    }
    
    if(arr[index]==target){
            list.add(index);
        }
        findallocc(arr,target,index+1);
    
   }
}
