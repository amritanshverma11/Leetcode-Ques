class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        char c[]=s.toCharArray();
        char a[]=t.toCharArray();
        int j=0;
        int f=0;
        for(int i=0;i<a.length;i++)
        {
            if(j==c.length)return true;
            if(c[j]==a[i])
                j++;
            else if(i+1<a.length)
            if(c[j]==a[i+1])
            {
                j++;
                i++;
            }
            else
            {
                f++;
                if(f>1)return false;
                j++;
            }
        }
        
     return j==c.length;
    }
}