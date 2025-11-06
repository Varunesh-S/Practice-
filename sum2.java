
import java.util.Scanner;

public class sum2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int last2 = n % 100;
        while(n>100){
            n/=10;
        }
        System.out.println("Sum: " + (last2 + n));

        

    }
}
