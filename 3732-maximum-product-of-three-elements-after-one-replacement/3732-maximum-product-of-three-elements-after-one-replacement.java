class Solution {
    public long maxProduct(int[] n) 
    {
        long m1=Integer.MIN_VALUE,m2=Integer.MIN_VALUE;
        int x=0;
        for(int i=1;i<n.length;i++)
        if(Math.abs(n[i])>m1)
        {
            m1=Math.abs(n[i]);
            x=i;
        }

        for(int i=0;i<n.length;i++)
        if(i==x)continue;
        else if(Math.abs(n[i])>m2)
        m2=Math.abs(n[i]);

        return m1*m2*100000;

    }
}