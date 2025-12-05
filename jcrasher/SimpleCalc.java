public class SimpleCalc {

    // Intentionally buggy methods for testing
    public static int divide(int a, int b) {
        // BUG: doesn't check for divide-by-zero
        return a / b;
    }

    public static int[] doubleArray(int[] nums) {
        // BUG: doesn't handle null or empty array
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[i] * 2;
        }
        return result;
    }

    public static int sumUpTo(int n) {
        // BUG: allows negative numbers
        int total = 0;
        for (int i = 0; i <= n; i++) {
            total += i;
        }
        return total;
    }
}

