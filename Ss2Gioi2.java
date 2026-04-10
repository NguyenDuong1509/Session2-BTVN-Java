import java.sql.SQLOutput;
import java.util.Scanner;

public class Ss2Gioi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào ba cạnh của tam giác");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

            if (a + b > c && a + c > b && b + c > a) {
                if (a == b && b == c) {
                    System.out.println("Tam giac deu");

                }
                else if (a * a + b * b == c * c ||
                        a * a + c * c == b * b ||
                        b * b + c * c == a * a) {
                    System.out.println("Tam giac vuong");
                }
                else if (a == b || a == c || b == c) {
                    System.out.println("Tam giac can");
                }
                else {
                    System.out.println("Tam giac thuong");
                }

            } else {
                System.out.println("Ba canh khong tao thanh tam giac");
            }
        }
}
