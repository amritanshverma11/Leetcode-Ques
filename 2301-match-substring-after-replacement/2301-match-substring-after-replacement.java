class Solution {
    public boolean matchReplacement(String s, String sub, char[][] ms) {
        
        char a[]=s.toCharArray();
        char c[]=sub.toCharArray();
        HashMap <Character,HashSet<Character>> m= new HashMap<>();
        for (char[] row : ms)
        m.computeIfAbsent(row[0],k-> new HashSet<>()).add(row[1]);
        for(int i=0;i<=a.length-c.length;i++)
        {
            int j=0;
            for(j=0;j<c.length;j++)
            {
                if(c[j]!=a[i+j])
                {
                    HashSet<Character> sa= m.get(c[j]);
                    if(sa== null || !sa.contains(a[i+j]))
                    break;
                }
            }
            if(j==c.length)return true;
        }
        return false;
    }
}