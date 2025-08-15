import java.util.*;
public class first {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
    //  int a=sc.nextInt();
    //  int b=sc.nextInt();
    //  System.out.print(Math.max(a,b)); 
    
        // char word=sc.next().trim().charAt(3);
        // if (word >='a' && word <= 'z'){

        // System.out.println(word);
        // }
        // else{
        //     System.out.println("Invalid");
        // }

        // fibbonachi sequence3
        //    int n=sc.nextInt();
        //    int a=0;
        //    int b=1;
        //    int count=2;
       
           
        //    while(count<=n){
        //     int temp=b;
        //     b=a+b;
        //     a=temp;
        //     count++;
            
        //    }
        //    System.out.println(b);

        // reverse of a number;
        // int num=sc.nextInt();
        // int temp=num;
        // int rev=0;
        // while(temp!=0){
        //     int rem=temp%10;
        //     temp=temp/10;
        //     rev=rev*10+rem;
        // }
        // System.out.println(rev);
       
        int n=sc.nextInt();
        System.out.println(isPrime(n));

        
}
static boolean isPrime(int n){
    if(n<=1){
       return false;
    }
    int c=2;
    while(c*c<=n){
        if(n%c==0){
            return false;
        }
       c++;
}
    if(c*c>n){
        return true;
    }
        return false;
}
}

