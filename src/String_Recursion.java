import java.util.*;
public class String_Recursion {
    public static void main(String[] args){
        String str="abc";
//        System.out.println(skip_apple(str));
//        SubsequenceAscii(str,"");
//        System.out.println(Subsequence_Arraylist(str,""));
//        Permutations("","abc");

//        ArrayList<String>ans=Permutationslist("","abc");
//        System.out.println(ans);

//        System.out.println(Permutationscount("","abc"));
        ArrayList<String> ans=PhoneNumber2("","23");
        System.out.println(ans);
    }

//Skip a character
    static String skip_char(String str,String emp,int i){
        if(i==str.length()){
            return emp;
        }
        if(str.charAt(i)!='a'){
            emp=emp+str.charAt(i);
        }
        return skip_char(str,emp,i+1);
    }

    static String skip_char2(String s,int i){
        if(i==s.length()){
            return "";
        }
        if(s.charAt(i)!='a'){
            return s.charAt(i)+skip_char2(s,i+1);
        }
        return ""+skip_char2(s,i+1);
    }

    //skip a string
    static  String skip_apple(String s){
        if (s.isEmpty()){
            return "";
        }
        if(s.startsWith("apple")){
            return skip_apple(s.substring(5));
        }
        return s.charAt(0)+skip_apple(s.substring(1));
    }

    static void Subsequence(String old,String neww){
        if(old.isEmpty()){
            System.out.println(neww);
            return  ;
        }

        char ch=old.charAt(0);
        Subsequence(old.substring(1),ch+neww);
        Subsequence(old.substring(1),neww);
    }

    static ArrayList<String> Subsequence_Arraylist(String old,String neww) {

        if (old.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(neww);
            return list;
        }
        char ch = old.charAt(0);

        ArrayList<String> left = Subsequence_Arraylist(old.substring(1), ch + neww);
        ArrayList<String> right = Subsequence_Arraylist(old.substring(1), neww);

        left.addAll(right);

        return left;
    }

    static void SubsequenceAscii(String old,String neww){
        if(old.isEmpty()){
            System.out.println(neww);
            return  ;
        }

        char ch=old.charAt(0);
        SubsequenceAscii(old.substring(1),ch+neww);
        SubsequenceAscii(old.substring(1),neww);
        SubsequenceAscii(old.substring(1),(int)ch+neww);
    }

    static void Permutations(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        for(int i=0;i<=p.length();i++){
            String first=p.substring(0,i);
            String second = p.substring(i,p.length());
            Permutations(first+ch+second,up.substring(1));

        }
    }

    static ArrayList<String> Permutationslist(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        char ch=up.charAt(0);
        for(int i=0;i<=p.length();i++){
            String first=p.substring(0,i);
            String second = p.substring(i,p.length());
            ans.addAll(Permutationslist(first+ch+second,up.substring(1)));

        }
        return ans;
    }

    static int Permutationscount(String p,String up){
        if(up.isEmpty()){
            return 1;
        }
        int count=0;
        char ch=up.charAt(0);
        for(int i=0;i<=p.length();i++){
            String first=p.substring(0,i);
            String second = p.substring(i,p.length());
            count= count + Permutationscount(first+ch+second,up.substring(1));

        }
        return count;
    }

    static void PhoneNumber(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
        }
        int digit = up.charAt(0)-'0';
        for(int i =((digit-1)*3);i<digit*3;i++){
            char ch = (char)('a'+i);
            PhoneNumber(ch+p,up.substring(1));
        }
    }

    static ArrayList<String> PhoneNumber2(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans=new ArrayList<>();
        int digit = up.charAt(0)-'0';
        for(int i =((digit-1)*3);i<digit*3;i++) {
            char ch = (char) ('a' + i);
            ans.addAll(PhoneNumber2(ch + p, up.substring(1)));
        }
        return ans;
    }
}