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
        int i=0;
        int j=noAlphaNum.length()-1;
        while(i<j){
            if(noAlphaNum.charAt(i)!=noAlphaNum.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}

























