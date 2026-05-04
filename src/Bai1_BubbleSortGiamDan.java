import java.util.Scanner;

public class Bai1_BubbleSortGiamDan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so luong phan tu: ");
        int n = Integer.parseInt(scanner.nextLine());

        int[] arr = new int[n];
        System.out.println("Nhap cac phan tu cua mang:  ");
        for(int i =0;i<n;i++){
            System.out.println("Nhap phan tu thu " + (i+1) + ": ");
            arr[i] = Integer.parseInt(scanner.nextLine());
        }

        bubbleSort(arr);
        System.out.println("Mang sau khi sap xep giam dan: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void bubbleSort(int[] arr){
        for(int i=0;i<arr.length - 1;i++){
            for(int j = 0;j<arr.length -i-1;j++){
                if(arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
}
