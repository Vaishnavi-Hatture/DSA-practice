public class Find_the_K_Beauty{
   
    public int divisorSubstrings(int num, int k) {
        String s = String.valueOf(num);
        int count = 0;

        for (int i = 0; i <= s.length() - k; i++) {
            int divisor = Integer.parseInt(s.substring(i, i + k));
            if (divisor != 0 && num % divisor == 0) {
                count++;
            }
        }

        return count;
    }
}
