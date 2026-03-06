import java.util.Scanner;

public class BT06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập vào một số (100-999): ");
        int n = scanner.nextInt();

        if (n < 100 || n > 999) {
            System.out.println("Số nhập vào không hợp lệ");
        } else {

            int hundreds = n / 100;
            int tens = (n % 100) / 10;
            int units = n % 10;

            String result = "";

            switch (hundreds) {
                case 1: result += "Một trăm "; break;
                case 2: result += "Hai trăm "; break;
                case 3: result += "Ba trăm "; break;
                case 4: result += "Bốn trăm "; break;
                case 5: result += "Năm trăm "; break;
                case 6: result += "Sáu trăm "; break;
                case 7: result += "Bảy trăm "; break;
                case 8: result += "Tám trăm "; break;
                case 9: result += "Chín trăm "; break;
            }

            if (tens == 0 && units != 0) {
                result += "lẻ ";
            } else if (tens == 1) {
                result += "mười ";
            } else if (tens > 1) {
                String[] words = {"", "", "hai mươi ", "ba mươi ", "bốn mươi ", "năm mươi ", "sáu mươi ", "bảy mươi ", "tám mươi ", "chín mươi "};
                result += words[tens];
            }

            if (units != 0) {
                if (units == 1 && tens > 1) {
                    result += "mốt";
                } else if (units == 5 && tens > 0) {
                    result += "lăm";
                } else {
                    String[] words = {"", "một", "hai", "ba", "bốn", "năm", "sáu", "bảy", "tám", "chín"};
                    result += words[units];
                }
            }

            System.out.println("Kết quả: " + result.trim());
        }
        scanner.close();
    }
}