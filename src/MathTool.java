public class MathTool {
    public static int factorial_recursive(int n){
        if (n == 1) return 1;
        return n * factorial_recursive(n-1);
    }

    public static int factorial_iterated(int n) {
        int r = 1;
        for (int i = 1; i < n; i++){
            r *= i;
        }
        return r;
    }
}