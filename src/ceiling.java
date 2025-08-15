public class ceiling {
    public static void main(String[] args) {
        int [] arr={10,20,30,40,45,50,60,70};
        int target=22;
        int result=ceil(arr,target);
        System.out.println(result);
    }
    public static int ceil(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        
        if(target>arr[end]){
            return -1;
        }
        while(start<=end){
            int mid=start+(end-start)/2;
           
            if(arr[mid]<target){
                start=mid+1;
            }
            else if(arr[mid]>target){
                end=mid-1;
            }
            else{
                return mid;
            }
        }
        return arr[start];
    }
}
