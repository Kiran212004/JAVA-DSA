import java.util.Scanner;
public class App {
    public static void main(String[] args){
        // int a=10;
        // float b=9.27f;
        // char c='j';
        // double d=5.68901;
        // byte e=10;
        // short s=1024;
        // double result=(a+b)+(c*d)+(e-s);
        // System.out.print(result);
        // System.out.println("Hello, World!");
        // System.out.println("Hello, World! హాయ్");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        // for(int i=1;i<n;i++){
            
        //     if(isArmstrong(i)){
        //         System.out.println(i);
        //     }
        // }
        System.out.println(isArmstrong(n));

    }
    static boolean isArmstrong(int n){
        int temp = n;
        int sum = 0;
        while(temp!=0){
            int rem = temp%10;
            sum = sum + (rem*rem*rem);
            temp=temp/10;
        }
        if(n==sum){
            return true;
    }
        else{
             return false;
    }
}
}
