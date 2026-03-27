import java.util.Scanner;
public class task15 {
    public static void perm(String s, String ans){
        if(s.length() == 0){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            String newStr = s.substring(0,i) + s.substring(i+1);
            perm(newStr, ans + c);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        perm(s,"");
    }
}