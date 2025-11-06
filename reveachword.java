import java.util.*;
public class reveachword {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        String words[] = s.split(" ");
        int n = words.length;
        String res = "";
        for(int i=0;i<n;i++){
            res += rev(words[i]+" ");
        }
        System.out.print(res);
    
    }
    public static String rev(String s){
        int n = s.length();
        String sb = "";
        for(int i=n-1;i>=0;i--){
            sb += s.charAt(i);
        }
        return sb;
    }
}
