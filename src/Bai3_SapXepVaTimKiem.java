import java.util.Scanner;

public class Bai3_SapXepVaTimKiem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so luong phan tu cua mang: ");
        int n = Integer.parseInt(scanner.nextLine());

        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Nhap phan tu thu " + (i+1) + ": ");
            arr[i] = Integer.parseInt(scanner.nextLine());
        }

        //Sap xep truoc
        bubbleSort(arr);
        System.out.println("Mang sau khi sap xep giam dan: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        //Tim kiem sau
        System.out.print("Nhap so can tim: ");
        int searchValue = Integer.parseInt(scanner.nextLine());

        int index = binarySearch(arr, searchValue);
        if(index!=-1){
            System.out.println("Tim thay " + searchValue + " tai vi tri: " + index);
        }else{
            System.out.println("Khong tim thay " + searchValue + " trong mang!");
        }
        scanner.close();
}
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static int binarySearch(int[] arr, int searchValue) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == searchValue) {
                return mid;
            } else if (arr[mid] > searchValue) {
                low = mid + 1;
            } else {
                high = mid -1;
            }
        }
        return -1;
    }
}
