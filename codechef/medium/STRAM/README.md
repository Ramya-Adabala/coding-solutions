# STRAM

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Strength of the Army

Winter is approaching, and Jon Snow is preparing his army of $N$ soldiers. Soldier $i$ has strength $A_i$.

A  **clan**  is a non-empty selection of soldiers whose strengths have a  **greatest common divisor greater than $1$**. If a clan contains $K$ soldiers and their strengths have GCD $G$, its strength is $K\times G$.

The strength of the army is the  **sum of the strengths of all possible clans**. Find this sum modulo $10^9+7$.

Soldiers are distinguished by their positions in the array. Selections containing different soldiers are different clans, even if their strength values are equal. The selected soldiers do not need to occupy consecutive positions.

### Input Format
- The first line contains an integer $N$, the number of soldiers.
- The second line contains $N$ space-separated integers $A_1,A_2,\ldots,A_N$.
### Output Format

Print a single integer — the strength of the army modulo $10^9+7$.

### Constraints
- $1 \le N \le 2\times10^5$
- $1 \le A_i \le 10^6$
### Sample 1:
Input
Output

```
3
3 3 1
```

```
12
```

### Explanation:

There are three valid clans: soldier $1$ alone, soldier $2$ alone, and soldiers $1$ and $2$ together. Their strengths are $3$, $3$, and $2\times3=6$, giving a total of $12$.

Any selection containing soldier $3$ has GCD $1$ and is not a clan.

### Sample 2:
Input
Output

```
4
2 3 4 6
```

```
39
```

### Explanation:

The four single-soldier clans contribute $2+3+4+6=15$.

The valid two-soldier clans consist of soldiers with strengths $(2,4)$, $(2,6)$, $(3,6)$, and $(4,6)$, contributing $4+4+6+4=18$.

The clan consisting of soldiers with strengths $(2,4,6)$ contributes $3\times2=6$. No other clan is valid, so the total is $15+18+6=39$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T15:26:00.942Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/STRAM)