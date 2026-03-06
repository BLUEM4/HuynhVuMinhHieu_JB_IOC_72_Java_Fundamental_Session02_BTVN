import java.util.Scanner;
//[ Giỏi ] Kiểm tra tính hợp lệ của tam giác
public class BT04 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập 3 số nguyên dương: ");
        System.out.print("Cạnh a: ");
        int a = sc.nextInt();
        System.out.print("Cạnh b: ");
        int b = sc.nextInt();
        System.out.print("Cạnh c: ");
        int c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Đây là Tam giác đều.");
            }
            else if (a * a == b * b + c * c || b * b == a * a + c * c || c * c == a * a + b * b) {
                System.out.println("Đây là Tam giác vuông.");
            }
            else if (a == b || b == c || a == c) {
                System.out.println("Đây là Tam giác cân.");
            }
            else {
                System.out.println("Đây là Tam giác thường.");
            }

        } else {

            System.out.println("Ba cạnh không tạo thành tam giác.");
        }

        sc.close();
    }
}
