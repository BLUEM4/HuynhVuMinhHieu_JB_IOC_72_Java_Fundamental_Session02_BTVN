import java.util.Scanner;
// [ Giỏi ] Tính tổng các chữ số của một số nguyên
public class BT03 {
    public static void main (String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Nhập số nguyên N: ");
        int n = sc.nextInt();

        if (n < 0){
            n = -n;
        }

        int sum = 0;
        while (n > 0) {
            int lastDigit = n % 10;
            sum =  sum + lastDigit;
            n = n / 10;
        }
        System.out.println("Tổng các chữ số = " + sum);
        sc.close();
    }
}
