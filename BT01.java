import java.util.Scanner;
// [ Khá ] Tính tổng các số từ 1 đến N
public class BT01 {
     public static void  main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the number N :");
         int n = sc.nextInt();

         if(n<0){
             System.out.println("Invalid Number");
         }else{
             int sum = 0;
             for (int i = 1; i <= n; i++) {
                 sum = sum + i;
             }
             System.out.println(sum);
         }
         sc.close();

     }
}
