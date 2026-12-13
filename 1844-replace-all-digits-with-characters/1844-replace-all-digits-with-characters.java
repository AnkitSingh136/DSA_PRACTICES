class Solution {
    public String replaceDigits(String s) {
        String result="";
        int a=0;
        for(int i=0;i<s.length();i++)
        {
            if(i%2==0){
                a=(int) s.charAt(i);
                result+=s.charAt(i);
            }
            else{
                int digit=s.charAt(i) - '0';
                result+=(char)(a+digit); 
            }
        }
        return result;  
    }
}