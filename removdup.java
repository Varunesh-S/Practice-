
public class removdup {
    public static void main(String args[]){
        String s = "abcaabcade";
        String ans = "";
        int n = s.length();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(s.indexOf(ch)!=i){
                continue;
            }
            ans+=ch;
        }
        System.out.print(ans);
    }
}
    
