public class StringDemo {

    public static void main(String[] args){
     
String s = "rabbit";
      
      
       for(int i=0; i<s.length(); i++){
           char ch = s.charAt(i);
           for(int j=i+1; j<s.length(); j++)
               if(ch==s.charAt(j)){
                   s=s.replace(ch,' ');
               }
               }   
       s=s.replace(" ","");
        System.out.println(s);
   }
}
