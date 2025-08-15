import java.util.*;

public class search {
    public static void main(String[] args) {
       // String str="kiran";
        // String[] arr=new String[10];
        // for(int i=0;i<str.length();i++){
        //     arr[i]=String.valueOf(str.charAt(i));
        // }
        // System.out.println(Arrays.toString(arr));
     //  System.out.println("arr="+Arrays.toString(str.toCharArray()));

     int[][] nums={{1,2,3,6},{9,3,8,6,1},{6,3}};
     int target=6;
     int[] ans=arraysearch(nums,target);
     System.out.println(Arrays.toString(ans));
    }
    static int[] arraysearch(int[][] arr,int target){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==target){
                   return new int[] {i,j};
                   
            }
    }
   
}
return new int[] {-1,-1};
    }
}