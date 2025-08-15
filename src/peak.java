public class peak {
    public static void main(String[] args) {
        int[] arr={1,3,4,5,4,3,2,1};
        int target=1;
        int result=search(arr,target);
        System.out.println(result);
        
    }
    public static int search(int[] arr,int target){
        int peak=peakindex(arr);
        int firsttry=orderagnostic(arr,target,0,peak );
        if(firsttry!=-1){
            return firsttry;
        }
        return orderagnostic(arr,target,peak+1,arr.length-1);
    }
    public static int peakindex(int[] arr){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end=mid;
            }
            else{
                start=mid+1;
            }
        }
        return start;
    }
    public static int orderagnostic(int[] arr,int target,int start,int end){
        boolean isasc=arr[start]<arr[end];

        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(isasc){
                if(arr[mid]>target){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
            else{
                if(arr[mid]>target){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
          
        }
      return -1; 
    }
}
