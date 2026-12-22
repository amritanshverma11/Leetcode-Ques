class Solution {
    public int minDeletion(String s, int k) {
      int [] a= new int   [26];int d=0;
      for(char c:s.toCharArray())
      {
        if(a[c-'a']==0)
        d++;
        a[c-'a']++;
      }
      if(k==d)return 0;
      int []x= new int [d];
      d=0;
      for(int i:a)
      if(i!=0)x[d++]=i;
      int f=0;
      int dd=d;
      while(k<dd)
      {
        int m=Integer.MAX_VALUE;
        int j=-1;
        for(int i=0;i<d;i++)
        {
            if(x[i]!=0)
            {
                if(x[i]<m)
                {
                    j=i;
                    m=x[i];
                }
            }
        }
        f+=m;
        x[j]=0;
        dd--;
      }
    return f;
    }
}