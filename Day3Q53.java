import java.util.*;

public class Day3Q53 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int n = sc.nextInt();

        int ans = sum(n);

        System.out.println("Sum = " + ans);
    }

    public static int sum(int n) {

        if (n == 1) {
            return 1;
        }

        return n + sum(n - 1);
    }
}