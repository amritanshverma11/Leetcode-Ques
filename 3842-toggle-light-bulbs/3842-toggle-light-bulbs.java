class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        boolean a[]= new boolean[101];
        for(int i=0;i<b.size();i++)
        a[b.get(i)]=!a[b.get(i)];
            
        ArrayList<Integer> l= new ArrayList<>();
        for(int i=1;i<101;i++)
        if(a[i])l.add(i);
        return l;
    }
}