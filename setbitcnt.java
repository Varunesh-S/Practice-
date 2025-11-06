import java.util.*;
public class setbitcnt {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int setbitcnt = 0;
        while(n>0){
            int last = n &1;
            if(last==1){
                setbitcnt++;
            }
            n = n>>1;
        }
        System.out.println("Set bit count: " + setbitcnt);
        
    }
}
