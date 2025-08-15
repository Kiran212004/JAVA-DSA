public class ptr {
    public static void main(String[] args) {
        //pattern1(4,4);
        pattern3(4,7);
    }
    public static void pattern1(int n,int m){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern2(int n,int m){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern3(int n, int m) {
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < m; j++) {
                System.out.print("*");
            }
            // int s = (n - i - 1) * 2;
            // for (int l = 0; l <s; l++) {
            //     System.out.print(" ");
            // }
            // for (int x = 0; x < m; x++) {
            //     System.out.print("*");
            // }
    
            System.out.println();
        }
    }
    
    
}


