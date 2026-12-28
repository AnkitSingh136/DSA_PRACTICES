class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> tag = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (tag.containsKey(arr[i])) {
                tag.put(arr[i], tag.get(arr[i]) + 1);
            } else {
                tag.put(arr[i], 1);
            }
        }

        HashMap<Integer, Integer> ntag = new HashMap<>();
        for (int key : tag.keySet()){
            if (ntag.containsKey(tag.get(key))){
                return false;   
            }
            ntag.put(tag.get(key), 1);
        }

        return true;
    }
}