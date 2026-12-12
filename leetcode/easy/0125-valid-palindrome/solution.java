class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        if(s.equals(" ")) return true;
        String t="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isLetterOrDigit(ch))
            t=t+ch;
        }
        int k=0,l=t.length()-1;
       while(k<l){
        if(t.charAt(k)!=t.charAt(l)){
        return false;}
        k++;l--;
    }
    return true;
    }
}