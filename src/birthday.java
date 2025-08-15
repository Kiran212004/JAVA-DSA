import java.util.*;
public class birthday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
        float y=x-1;
        float p=1.0f;
        while(y>0){
            p=p*((365-y)/365);
            y=y-1;
        }
        
        float n;
        n=1-p;
      
        System.out.println(n);
       

    }
}
