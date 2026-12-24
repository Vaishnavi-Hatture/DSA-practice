public class Average_Value_of_Even_Numbers{
   
    public int averageValue(int[] nums) {
        long sum = 0;
        int count = 0;

        for (int num : nums) {
            if (num % 6 == 0) { // even and divisible by 3
                sum += num;
                count++;
            }
        }

        return count == 0 ? 0 : (int) (sum / count);
    }
}
