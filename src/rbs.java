public class rbs {
    public static void main(String[] args) {
        int[] arr={4,5,6,7,0,1,2};
        int pivot=peak(arr);
        int result=pivot+1;
        System.out.println(result);
    }
    public static int peak(int[] arr){
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid=start+(end-start)/2;
            if (mid<end && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            else if(mid > start && arr[mid]<arr[mid-1]){
                return mid-1;

            }
            else if(arr[mid]<=arr[start]){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
            
        }
        return -1;
    }
}
