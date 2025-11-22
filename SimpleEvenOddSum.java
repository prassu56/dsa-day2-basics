import java.util.Scanner;

public class SimpleEvenOddSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int evenSum = 0, oddSum = 0;

        System.out.println("Enter the numbers:");
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }

        System.out.println("Even sum = " + evenSum);
        System.out.println("Odd sum = " + oddSum);

        sc.close();
    }
}
