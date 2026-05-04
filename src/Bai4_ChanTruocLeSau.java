import java.util.Scanner;

public class Bai4_ChanTruocLeSau {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so phan tu cua mang: ");
        int n = Integer.parseInt(scanner.nextLine());

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            arr[i] = Integer.parseInt(scanner.nextLine());
        }
        chanTruocLeSauGiuThuTu(arr);
        System.out.println("Mang sau khi chan truoc le sau: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void chanTruocLeSauGiuThuTu(int[] arr) {
        int[] tempArr = new int[arr.length];
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                arr[i] = tempArr[index];
                index++;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                arr[i] = tempArr[index];
                index++;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = tempArr[i];
        }
    }
}
