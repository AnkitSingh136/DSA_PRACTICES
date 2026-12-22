import java.util.Arrays;
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int result=0;
        for(int i=0;i<freq.length-k;i++)
        {
            result +=freq[i];
        }
        return result;
    }
}

