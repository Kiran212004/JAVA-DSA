public class string {
    public static void main(String[] args) {
        // StringBuilder builder=new StringBuilder();
        // builder.append("Hello");
        // builder.append("hi");
        // System.out.println(builder.toString());
        String str="hhhaahh";
        System.out.println(pallindrome(str));
        
        
    }
    public static boolean  pallindrome(String str){
        if(str.length()==0){
            return true;
        }
        str=str.toLowerCase();
        for(int i=0;i<str.length()-1;i++){
        char start=str.charAt(i);
        char end=str.charAt(str.length()-1-i);
        if(start!=end){
            return false;
        }
    }
    return true;
    }

   

    
}
