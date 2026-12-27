class Solution {
    public int longestOnes(int[] n, int k)
    {
        int m=0;
        int x=0,f=0;
        int a=0;
        int t=0;
        for(int i=0;i<n.length;i++)
        {
            if(n[i]==0)
            {
                a++;
                if(a==1)x=i;
                if(a<=k)
                f++;
                else
                {
                    a=0;
                    m= Math.max(m,f);
                    f=0;
                    i=x;
                }

            }
            else f++;
        }
         m= Math.max(m,f);
         return m;
    }
}