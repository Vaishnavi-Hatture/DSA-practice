public class Find_the_Pivot_Integer{
   
    public int pivotInteger(int n) {
        long totalSum = (long) n * (n + 1) / 2;
        int x = (int) Math.sqrt(totalSum);

        if ((long) x * x == totalSum) {
            return x;
        }
        return -1;
    }
}
