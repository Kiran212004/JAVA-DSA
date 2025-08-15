public class array {
   public static void main(String[] args) {
       int[] arr = {10,15,9,8,17,6};
       int high=0;
       for(int i=0;i<arr.length-1;i++){
        if(arr[i]>high){
            high=arr[i];
        }
       }
       System.out.println(high);
   } 
}
