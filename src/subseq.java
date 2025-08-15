import java.util.*;
public class subseq {
    public static void main(String[] args) {
        // System.out.println(skipapp("aappbapplecaeappdcapple"));
        System.out.println(subseeq("","abc"));
    }
    public static void sub(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);

        if(ch=='a'){
            sub(p,up.substring(1));
        }
        else{
            sub(p+ch,up.substring(1));
        }
    }


    public static String skip(String up){
        if(up.isEmpty()){
            return "";
        }
        char ch=up.charAt(0);

        if(ch=='a'){
            return skip(up.substring(1));
        }
        else{
            return ch+skip(up.substring(1));
        } 
    }

    public static String skipapple(String up){
        if(up.isEmpty()){
            return "";
        }
       

        if(up.startsWith("app")){
            return skipapple(up.substring(5));
        }
        else{
            return up.charAt(0)+skipapple(up.substring(1));
        }
    }

    public static String skipapp(String up){
        if(up.isEmpty()){
            return "";
        }
       

        if(up.startsWith("app") && !up.startsWith("apple")){
            return skipapp(up.substring(3));
        }
        else{
            return up.charAt(0)+skipapp(up.substring(1));
        }
    }


    // public static void subseq(String p,String up){
    //     if(up.isEmpty()){
    //         System.out.println(p);
    //         return ;
    //     }
    //     char ch=up.charAt(0);
    //     subseq(p+ch,up.substring(1));
    //     subseq(p,up.substring(1));
        
    // }

    public static ArrayList<String> subseeq(String p,String up){
        if(up.isEmpty()){
            
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch=up.charAt(0);
        ArrayList<String> left=subseeq(p+ch,up.substring(1));
        ArrayList<String> right=subseeq(p,up.substring(1));
        left.addAll(right);
        return left;
    }

    public static ArrayList<String> subseeqasci(String p,String up){
        if(up.isEmpty()){
            
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch=up.charAt(0);
        ArrayList<String> left=subseeqasci(p+ch,up.substring(1));
        ArrayList<String> right=subseeqasci(p,up.substring(1));
        ArrayList<String> asci=subseeqasci(p+(ch+0),up.substring(1));
        left.addAll(right);
        left.addAll(asci);
        return left;
    }


    //scatter pallindrome:

    
}
