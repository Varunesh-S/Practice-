
import java.io.*;
public class charfreq {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        String ans = "";
        int n = s.length();
        for(int i=0;i<n;i++){
            int cnt =1;
            char ch1 = s.charAt(i);
            if(s.indexOf(ch1)!=i){
                continue;
            }
            for(int j=0;j<n;j++){
                char ch2 = s.charAt(j);
                if(ch1==ch2&&i!=j)
                    cnt++;
            } 
            System.out.print(ch1+" : "+cnt+"\n");  
        }


    }
}
