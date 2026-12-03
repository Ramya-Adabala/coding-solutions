import java.io.*;
public class Main {
    static final BufferedInputStream in=new BufferedInputStream(System.in);
    static int nextInt() throws IOException {
        int c;do{c=in.read();}while(c!=-1 && c<=32);
        int x=0;while(c>='0' && c<='9'){x=x*10+c-'0';c=in.read();}return x;
    }
    public static void main(String[] args) throws Exception {
        int n=nextInt(),smallest=1000000000,largest=1;
        while(n-->0){int x=nextInt();smallest=Math.min(smallest,x);largest=Math.max(largest,x);}
        while(largest!=0){int r=smallest%largest;smallest=largest;largest=r;}
        System.out.println(smallest);
    }
}