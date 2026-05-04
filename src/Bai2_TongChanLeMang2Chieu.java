import java.util.Scanner;

public class Bai2_TongChanLeMang2Chieu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so luong hang: ");
        int soHang = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhap so luong cot: ");
        int soCot = Integer.parseInt(scanner.nextLine());

        int[][] arr = new int[soHang][soCot];
        for (int i = 0; i < soHang; i++) {
            for (int j = 0; j < soCot; j++) {
                System.out.print("Nhap so o thu [" + i + "][" + j + "]: ");
                arr[i][j] = Integer.parseInt(scanner.nextLine());
            }
        }
        int tongChan = 0;
        int tongLe = 0;
        for (int i = 0; i < soHang; i++) {
            for (int j = 0; j < soCot; j++) {
                if (arr[i][j] % 2 == 0) {
                    tongChan += arr[i][j];
                } else {
                    tongLe += arr[i][j];
                }
            }
        }
        System.out.println("Tong cac so chan trong mang: " + tongChan);
        System.out.println("Tong cac so le trong mang: " + tongLe);

    }
}
