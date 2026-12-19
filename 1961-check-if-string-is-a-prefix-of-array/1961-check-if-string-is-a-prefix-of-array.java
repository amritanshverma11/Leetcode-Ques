class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        StringBuilder a= new StringBuilder(s);
        StringBuilder b= new StringBuilder();
        for(String i:words)
        {
            b.append(i);
            if(a.compareTo(b)==0)return true;
        }
        return false;
    }
}