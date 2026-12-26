class Solution {
    public int longestSubarray(int[] n) {
       int f=0,s=0;
       int x=0,y=0;
       int m=0;
       for(int i=0;i<n.length;i++)
       {
        if(f==0)
        {
            if(n[i]==0)
            {
                f=1;
            }
            else x++;
        }
        else if (f==1)
        {
             if(n[i]==0)
            {
                m= Math.max((x+y),m);
                x=y;
                y=0;
            }
            else y++;
        }
       }
       m= Math.max((x+y),m);
       return (m==n.length)?m-1:m;
    }
}