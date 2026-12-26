class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        int a[]= new int [101];
        for(int i=0;i<b.size();i++)
            if(a[b.get(i)]==0)a[b.get(i)]=1;
            else a[b.get(i)]=0;
        ArrayList<Integer> l= new ArrayList<>();
        for(int i=1;i<101;i++)
        if(a[i]==1)l.add(i);
        return l;
    }
}