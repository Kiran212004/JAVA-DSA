import java.util.*;
public class permutations {
    public static void main(String[] args) {
        // ArrayList<String> ans=permu("","abc");
        // System.out.println(ans);/
        // System.out.println(alphacount("","12")); 
        // dice("",4);
         System.out.println(dice("",4));
    }
     public static ArrayList<String> permu(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> ans=new ArrayList<>();
            ans.add(p);
            return ans;
        }
        char ch=up.charAt(0);
        ArrayList<String> list=new ArrayList<>();

        for(int i=0;i<=p.length();i++){
            String f=p.substring(0,i);
            String s=p.substring(i,p.length());
            list.addAll(permu(f+ch+s,up.substring(1)));
        }
        return list;
    }

    public static ArrayList<String> alpha(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit=up.charAt(0)- '0';
        ArrayList<String> list=new ArrayList<>();
        for(int i=(digit-1)*3;i<(digit*3);i++){
            char ch=(char)('a'+i);
            list.addAll(alpha(p+ch,up.substring(1)));
        }
        return list;
    }
    public static int alphacount(String p,String up){
        if(up.isEmpty()){ 
            return 1;
        }
        int count=0;
        int digit=up.charAt(0)- '0';
       
        for(int i=(digit-1)*3;i<(digit*3);i++){
            char ch=(char)('a'+i);
            count=count+(alphacount(p+ch,up.substring(1)));
        }
        return count;
    }

    public static ArrayList<String> dice(String p,int target){
    if(target==0){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
    }
    ArrayList<String> list=new ArrayList<>();
    for(int i=1;i<=6 && i<=target;i++){
        list.addAll(dice(p+i,target-i));
    }
    return list;
}
}

   

