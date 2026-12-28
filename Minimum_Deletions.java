public class Minimum_Deletions{
    class Solution {
    public int minDeletion(String s, int k) {
        Map<Character , Integer> se = new HashMap<>();
        for(int i=0 ; i<s.length() ; i++){
            Integer c = se.get(s.charAt(i));
            se.put(s.charAt(i) , (c == null) ? 1 : c + 1 );
        }
        if(k >= se.size()){
            return 0;
        }
        int[] arr = new int[se.size()];
        int i = 0;
        for (int count : se.values()) {
            arr[i] = count;
            i++;
        }
        Arrays.sort(arr);

        int temp = 0;
        int n = se.size() - k;
        for (int j = 0; j < n ; j++) {
            temp += arr[j];
        }

        return temp;
    }
}
}