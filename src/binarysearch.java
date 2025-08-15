public class binarysearch {
    public static void main(String[] args) {
     
        int[] arr={10,20,30,40,50,60,70,80,90};
        int target=80;
        int result=binarySearch(arr,target);
        System.out.println(result);
    }
    public static int binarySearch(int[] arr,int target){
        int low=0;
        int high=arr.length-1;
        
        while(low<=high){
            int mid=(high+low)/2;
        if(target<arr[mid]){
            high=mid-1;
           
        }
        else if(target>arr[mid]){
            low=mid+1;
            
           
        }
        else{
            return mid;
        }
    }
        return -1;
    }
    
}
