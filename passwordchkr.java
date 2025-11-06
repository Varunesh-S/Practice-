import java.io.*;
public class passwordchkr {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int n = s.length();
        int splcnt=0,lowercnt=0,uppercnt=0,digcnt=0;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(Character.isLowerCase(ch))
                lowercnt++;
            else if(Character.isUpperCase(ch))
                uppercnt++;
            else if(Character.isDigit(ch))
                digcnt++;
            else
                splcnt++;
        }
        if(splcnt>0 && lowercnt>0 && uppercnt>0 && digcnt>0 && n>=8){
            System.out.print("VALID PASSWORD ");
        }
        else
            System.out.print("INVALID PASSWORD ");

    }
    
}
