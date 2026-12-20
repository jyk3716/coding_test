import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        double count = 0;
        int sum = 0;

        for (int i = 0; i < 10; i++) {
            int val = sc.nextInt();
            if (val < 250) {
                sum += val;
            } else {
                count = i;
                break;
            }
            count = 10;
        }
        System.out.printf("%d %.1f", sum, (sum / count));
    }
}