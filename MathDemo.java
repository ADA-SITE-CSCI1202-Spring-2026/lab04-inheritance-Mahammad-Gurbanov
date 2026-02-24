public class MathDemo {
    public static int min(int a, int b){
        return (a < b) ? a : b;
    }

    public static int max(int a, int b){
        return (a > b) ? a : b;
    }

    public static int sum(int[] args){
        int total = 0;
        for (int num : args){
            total += num;
        }
        return total;
    }

    public static float mean(int[] args){
        float meanValue = (float) MathDemo.sum(args) / args.length;
        return meanValue;
    }

    public static int factorial(int n){
        int res = 1;
        for (int i = 1; i <= n; i++){
            res *= i;
        }
        return res;
    }

    public static void main(String[] args) {
        int a = 10;
        int b = 12;
        int c = 5;
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println(min(a, b));
        System.out.println(max(a, b));
        System.out.println(sum(nums));
        System.out.println(mean(nums));
        System.out.println(factorial(c));
    }

}
