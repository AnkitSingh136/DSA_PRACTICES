class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        String noAlphaNum="";
        for (int i=0; i<s.length();i++){
            char c=s.charAt(i);
            if((c>='a' && c<='z') || (c>='0' && c<='9')){
                noAlphaNum+=c;
            }
        }
        String rev="";
        for (int i=noAlphaNum.length()-1;i>=0;i--){
            rev+=noAlphaNum.charAt(i);
        }
        return noAlphaNum.equals(rev);
    }
}






























