public class largest {
    public static void main(String[] args) {
        // int[] arr={1,3,5,7};
        // int res=secondlar(arr);
        // System.out.println(res);
        String str="Malayalam";
        System.out.println(pallindrome(str));
    }
    public static int largest(int[] arr){
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static int secondlar(int[] arr){
        int max1=0;
        int max2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max1 && arr[i]>max2){
                max2=max1;
                max1=arr[i];
            }
            else if(arr[i]>max2){
                max2=arr[i];
            }
        }
        return max2;
    }

    public static boolean pallindrome(String str){
        int i=0;
        int j=str.length()-1;
        String str1=str.toLowerCase();
        while(i<j){
        if(str1.charAt(i)==str1.charAt(j)){
            i++;
            j--;
        }
        else{
            return false;
        }
        
    }
    return true;
    }
}
