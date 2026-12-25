class Solution {
    public boolean isAnagram(String s,String t){
        int n=s.length();
        if(n!=t.length())return false;
        if(s.equals(t))return true;
        int[] f=new int[26];
        for(int i=0;i<n;i++)f[s.charAt(i)-97]++;
        for(int i=0;i<n;i++)if(--f[t.charAt(i)-97]<0)return false;
        return true;
    }
}