public class stringrec {
    public static void main(String[] args) {
        //skip("","abbcaddeaa");
        System.out.println(skipstrstr("abbappcadappledeaa"));
    }
    public static void skip(String sub,String str){
        if(str.isEmpty()){
            System.out.println(sub);
            return;
        }
        char ch=str.charAt(0);

        if(ch=='a'){
            skip(sub,str.substring(1));
        }
        else{
            skip(sub+ch,str.substring(1));
        }
    }

    public static String skip(String str){
        if(str.isEmpty()){
          
            return "";
        }
        char ch=str.charAt(0);

        if(ch=='a'){
            return skip(str.substring(1));
        }
        else{
           return ch+skip(str.substring(1));
        }
    }
    //to remove the particular str
    public static String skipstr(String str){
        if(str.isEmpty()){
          
            return "";
        }
        

        if(str.startsWith("apple")){
            return skipstr(str.substring(5));
        }
        else{
           return str.charAt(0)+skipstr(str.substring(1));
        }
    }
    //to remove substr like app and not apple 
    public static String skipstrstr(String str){
        if(str.isEmpty()){
          
            return "";
        }
        

        if(str.startsWith("app") && !str.startsWith("apple")){
            return skipstrstr(str.substring(3));
        }
        else{
           return str.charAt(0)+skipstrstr(str.substring(1));
        }
    }
}
