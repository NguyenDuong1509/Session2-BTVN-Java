import java.util.Scanner;

public class Ss2Kha1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("Nhập vào số nguyên N:");
        int N = sc.nextInt();
        if (N <= 0) {
            System.out.println("Số nhập vào không hợp lệ");
        } else {
            for(int i = 1; i < N; i++) {
                sum +=i;
            }
        }
        System.out.printf("Tổng các số từ 1 đến %d là %d",N,sum);

    }
}
