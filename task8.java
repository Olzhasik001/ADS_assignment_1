import java.util.Scanner;
public class task8 {
    public static boolean check(String s, int i){
        if(i == s.length()) return true;
        if(s.charAt(i) < '0' || s.charAt(i) > '9') return false;
        return check(s, i+1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        if(check(s,0)){
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}