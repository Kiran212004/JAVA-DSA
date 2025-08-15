public class infintearray {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50,60,70,80,90,100,110};
        int target=80;
        
        System.out.println(check(arr,target));
    }
    public static int check(int[] arr,int target){
        int start=0;
        int end=1;
        while(target > arr[end] && end<arr.length){
            int temp=end+1;
            end=Math.min(end + (end - start + 1) * 2, arr.length - 1);
            start=temp;
            
        }
        return binarySearch(arr, target,start,end);
    }
    public static int binarySearch(int[] arr,int target,int start,int end){
        
        while(start<=end){

            int mid=start+(end-start)/2;

            if(target < arr[mid]){
                end=mid-1;
           
            }
            else if(target>arr[mid]){
                start=mid+1;
            
           
            }
            else{
                return mid;
            }
    }
        return -1;
    }
}
