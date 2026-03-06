import java.util.Scanner;

public class BT07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("Nhập vào số nguyên dương N: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Số nhập vào không hợp lệ. Vui lòng nhập lại!");
                scanner.next();
            }
            n = scanner.nextInt();
            if (n < 0) {
                System.out.println("Số nhập vào không hợp lệ. Vui lòng nhập lại!");
            }
        } while (n < 0);

        System.out.println("Các số Armstrong từ 0 đến " + n + " là:");

        for (int i = 0; i <= n; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }

        scanner.close();
    }

    public static boolean isArmstrong(int number) {
        if (number == 0) return true;

        int temp = number;
        int count = 0;

        int checkCount = number;
        while (checkCount > 0) {
            checkCount /= 10;
            count++;
        }

        double sum = 0;
        int checkSum = number;
        while (checkSum > 0) {
            int digit = checkSum % 10;
            sum += Math.pow(digit, count);
            checkSum /= 10;
        }

        return (int)sum == number;
    }
}