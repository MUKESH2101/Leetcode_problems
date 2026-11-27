class Solution {
    public boolean isPalindrome(String s) {
         s = s.toLowerCase();
        char[] ch=s.toCharArray();
        String a="";
        for(char s1:ch){
            if(Character.isLetterOrDigit(s1)){
                a+=s1;
            }
        }
        int l=0;
        int r=a.length()-1;
        while(l<r){
            if(a.charAt(l)!=a.charAt(r)){
               return false;
            }
            l++;
            r--;
        }
        return true;
    }
}