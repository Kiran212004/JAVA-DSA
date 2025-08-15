public class recursion {
    public static void main(String[] args) {
        int n=6;
        int res=fib(n);
        System.out.println(res);
    }
    public static int fib(int n){
        if(n<2){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
}
