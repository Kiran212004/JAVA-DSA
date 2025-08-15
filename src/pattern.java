

public class pattern {
    public static void main(String[] args) {
        int n=6;
        pattern31(n);
     
    }
    public static void pattern0(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern1(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
     public static void pattern2(int n){
        for(int i=0;i<n;i++){
            for(int j=n;j>=i;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void pattern3(int n){
        for(int i=0;i<2*n;i++){
            int columns=i>n?2*n-i:i;
            for(int j=0;j<columns;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern28(int n){
        int k=1;
        for(int i=1;i<=n;i++){
           
            int columns=i>n?2*n-i:i;
            int spaces=n-columns;
            for(int s=0;s<spaces;s++){
                System.out.print(" ");
            }
            
            for(int j=1;j<=columns;j++){
                
                System.out.print(k +" ");
                k++;
                
                
            }
        
            System.out.println();
        }
    }

    public static void pattern30(int n){
        
        for(int i=1;i<=n*2;i++){
           
            int columns=i>n?2*n-i:i;
            
            for(int s=0;s<n-columns;s++){
                System.out.print("  ");
            }
            
            for(int j=columns;j>=1;j--){
                
                System.out.print(j +" ");                
            }
            for(int j=2;j<=columns;j++){
                
                System.out.print(j +" ");                
            }
        
            System.out.println();
        }
    }

    public static void pattern31(int n){
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                int index=Math.min(Math.min(i, j),Math.min(n-i,n-j));
                System.out.print(index+" ");
            }
            System.out.println();
        }
        
    }

    
    public static void pattern32(int n){
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                int index=Math.min(Math.min(i, j),Math.min(n-i,n-j));
                System.out.print(index+" ");
            }
            System.out.println();
        }
        
    }
}
