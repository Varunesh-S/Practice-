import java.util.*;
public class repnum {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int start = in.nextInt();
        int end = in.nextInt();
        int cnt =0;
        for(int i=start;i<=end;i++){
            if(isrep(i))
                cnt++;
        }
        System.out.print(cnt);
    }
    public static boolean isrep(int n){
       String sb ="";
         while(n>0){
              int digit = n%10;
              if(sb.contains(String.valueOf(digit)))
                return false;
              sb+=(digit);
              n /= 10;

         }
            return true;

    }
}
