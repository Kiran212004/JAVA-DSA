import java.util.*;
public class ScatterPallindrome {
    public static void main(String[] args) {
       //System.out.println(subs("abcba"));
       String p = "abcba";
       ArrayList<String> substrings = subs(p);
       System.out.println(substrings);
    }
    // public static ArrayList<String> scatter(String p,String up){
    //    if(up.isEmpty()){
    //     ArrayList<String> list=new ArrayList<>();
    //     list.add(p);
    //     return list;
    //    }
    //    char ch=up.charAt(0);
    //    ArrayList<String> left=scatter(p+ch,up.substring(1));
    //    ArrayList<String> right=scatter(p,up.substring(1));
    //    left.addAll(right);
    //    return left;
    // }

    public static ArrayList<String> subs(String p){
        ArrayList<String> list=new ArrayList<>();

        for(int i=0;i<p.length();i++){
            for(int k=i+1;k<=p.length();k++){
                list.add(p.substring(i,k));
            }
        }
        return list;
    }
}
