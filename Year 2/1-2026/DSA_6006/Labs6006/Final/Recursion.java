package Final;

public class Recursion {
    static int factorial(int n) {
        if ( n == 0 || n == 1) return 1;
        return n * factorial(n-1);
    }

    static int fibonacci(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        return fibonacci(n-2) + fibonacci(n-1);
    }

    static int dpFibonacci(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i-2] + dp[i-1];
        }
        return dp[n];
    }

    static int dpFactorial(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i-1] * i;
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(fibonacci(9));
        System.out.println(dpFibonacci(9));

        System.out.println(factorial(6));
        System.out.println(dpFactorial(6));
    }  
}
