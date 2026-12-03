import java.io.*;
public class Main {
    static final BufferedInputStream in=new BufferedInputStream(System.in);
    static int nextInt() throws IOException {
        int c;do{c=in.read();}while(c!=-1 && c<=32);
        int x=0;while(c>='0' && c<='9'){x=x*10+c-'0';c=in.read();}return x;
    }
    public static void main(String[] args) throws Exception {
        final long MOD=1000000007L;
        int n=nextInt(),maximum=1;int[] frequency=new int[1000001];
        for(int i=0;i<n;++i){int x=nextInt();++frequency[x];maximum=Math.max(maximum,x);}
        long[] power=new long[n+1],exact=new long[maximum+1];power[0]=1;
        for(int i=1;i<=n;++i)power[i]=power[i-1]*2%MOD;
        long answer=0;
        for(int d=maximum;d>=2;--d){
            int count=0;for(int z=d;z<=maximum;z+=d)count+=frequency[z];
            if(count==0)continue;
            long value=count*power[count-1]%MOD;
            for(int z=d+d;z<=maximum;z+=d)value-=exact[z];
            exact[d]=(value%MOD+MOD)%MOD;
            answer=(answer+d*exact[d])%MOD;
        }
        System.out.println(answer);
    }
}