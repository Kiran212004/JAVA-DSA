public class firstlast {
    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3,4, 5,};
        int target=1;
        int firstIndex = first(arr, target);
        int lastIndex = last(arr, target);
        System.out.println("[" + firstIndex +"," + lastIndex +"]");
    }
    public  static int first(int[] arr,int target){
        int n=arr.length-1;
        for(int i=0;i<=n;i++){
            if(arr[i]==target){
                return i;
            }
            
        }
        return -1;
    }
    public static int last(int[] arr,int target){
        int n=arr.length-1;
        for(int k=n;k>=0;k--){
            if(arr[k]==target){
                return k;
            }
           
        }
        return -1;
    }
}
