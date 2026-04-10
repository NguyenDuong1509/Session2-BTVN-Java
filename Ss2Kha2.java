import java.util.Scanner;

public class Ss2Kha2 {
    public static void main(String[] args) {
        System.out.println("Nhập vào số tháng (1-12):");
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        switch (i) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                System.out.println("Tháng"+i +" có 31 ngày");
                break;
            case 4: case 6: case 9 : case 11:
                System.out.println("Tháng"+i +" có 30 ngày");
                break;
            case 2:
                System.out.println("Tháng"+ i +" có 28 ngày nếu năm nhuận là 29 ngày");
                break;
            default:
                System.out.println("Nhập vào số tháng không đúng!");
                break;
        }
        sc.close();
    }
}
