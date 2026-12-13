import java.util.*;
public class String_Recursion {
    public static void main(String[] args){
        String str="abc";
//        System.out.println(skip_apple(str));
//        SubsequenceAscii(str,"");
        System.out.println(Subsequence_Arraylist(str,""));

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
        ArrayList<String> list = new ArrayList<>();

        if (old.isEmpty()) {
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




}