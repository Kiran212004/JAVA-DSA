import java.util.*;
public class reverse {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int temp=x;
        int a=0;
        int rem;
        while(temp>0 || temp<0){
            rem=temp%10;
            a=(a*10)+rem;
            temp=temp/10;
        }
        if(a>Math.pow(2,31) || a<Math.pow(-2,31)){
           System.out.println(0);
        }
        System.out.println(a);
    }
}
