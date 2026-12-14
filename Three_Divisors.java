public class Three_Divisors{
    
    public boolean isThree(int n) {
        int root = (int) Math.sqrt(n);
        if (root <= 1 || root * root != n) {
            return false;
        }
        return isPrime(root);
    }

    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }
}
