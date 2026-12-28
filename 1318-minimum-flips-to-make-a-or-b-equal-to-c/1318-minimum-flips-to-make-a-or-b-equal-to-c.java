class Solution {
    public int minFlips(int a, int b, int c) {
        int o=1;
        int x=(a|b)^c;
        int f=0;
        int s=(a&b);

        while(x>0)
        {
            if((x&1)==1)f++;
            x=x>>1;
            o=0;
        }
        while(o==0&&s>0)
        {
            if(((s&1)==1)&&((c&1)==0))
            f++;
            s=s>>1;
            c=c>>1;
        }
        return f;
    }
}