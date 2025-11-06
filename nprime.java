import java.io.*;
public class nprime {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt((br.readLine()));
        int cnt =0;
        int prime=0;
        for(int i=0;i<10000;i++){
            if(isprime(i))
                cnt++;
            if(cnt==n){
                prime = i;
                break;
            }
        }
        System.out.print(prime);
    }
    public static boolean isprime(int n){
        if(n<=1) return false;
        if(n==2) return true;
        for(int i=2;i<n;i++){
            if(n%i==0)
                return false;
        }
        return true;
    }
    
}
