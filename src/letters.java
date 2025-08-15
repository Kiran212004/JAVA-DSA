public class letters {
    public static void main(String[] args) {
        char [] arr={'a','c','h','m','r'};
        char target='q';
        char result=lett(arr,target);
        System.out.println(result);
    }
    public static char lett(char[] arr,char target){
        int start=0;
        int end=arr.length-1;
        
        while(start<=end){
            int mid=start+(end-start)/2;
           
            if(arr[mid]>target){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return arr[start%arr.length];
    }
}
