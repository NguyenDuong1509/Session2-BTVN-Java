import java.util.Scanner;

public class Ss2Gioi1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số N:");
        int N = sc.nextInt();
        if(N < 0) {
            N = -N;
        }
        int sum  = 0;
        while (N>0) {
            int chuSo = N % 10;
            sum += chuSo;
            N= N/10;
        }
        System.out.println("Tổng các chữ số:" + sum);

    }
}
