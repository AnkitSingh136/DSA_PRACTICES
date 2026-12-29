class Solution {
    public int lengthOfLongestSubstring(String s) {

        int max=0;
        HashMap<Character,Integer> tag = new HashMap<>();
        int j=0;
        for(int i= 0; i<s.length(); i++){
            if(tag.containsKey(s.charAt(i))){
                tag.put(s.charAt(i),tag.get(s.charAt(i))+1);
            }
            else{
                tag.put(s.charAt(i),1);
            }
            while(tag.get(s.charAt(i))>1){
                tag.put(s.charAt(j),tag.get(s.charAt(j))-1);
                j++;
            }
            int compare= i-j+1;
            if(compare>max){
                max=compare;
            }
        }
        return max; 
    }
}