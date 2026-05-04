import java.sql.SQLOutput;
import java.util.Scanner;

public class Bai5_QuanLyDiemSinhVien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so luong sinh vien: ");
        int n = Integer.parseInt(scanner.nextLine());
        double[] diemSo = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap diem cua sinh vien thu " + (i + 1) + ": ");
            diemSo[i] = Double.parseDouble(scanner.nextLine());
        }
        boolean isSorted = false;
        boolean isAscending = true;
        int choice = 0;
        do {
            System.out.println("--- QUAN LY DIEM SINH VIEN ---");
            System.out.println("1. Xem tat ca diem");
            System.out.println("2. Sap xep diem");
            System.out.println("3. Tim kiem diem");
            System.out.println("4. Thong ke diem");
            System.out.println("5. Thoat");
            System.out.println("Lua chon cua ban: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("\n--- DANH SACH DIEM ---");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Diem cua sinh vien thu " + (i + 1) + ": " + diemSo[i]);
                    }
                    System.out.println();
                    break;
                case 2:
                    System.out.println("\n --- BANG XEP HANG ---");
                    System.out.println("1. Sap xep tang dan");
                    System.out.println("2. Sap xep giam dan");
                    System.out.println("Moi ban chon chieu sap xep: ");
                    int sortChoice = Integer.parseInt(scanner.nextLine());

                    if (sortChoice == 1) {
                        bubbleSort(diemSo, true);
                        isSorted = true;
                        isAscending = true;
                        System.out.println("Da sap xep tang dan thanh cong!");
                    } else if (sortChoice == 2) {
                        bubbleSort(diemSo, false);
                        isSorted = true;
                        isAscending = false;
                        System.out.println("Da sap xep giam dan thanh cong!");
                    } else {
                        System.out.println("Lua chon khong hop le!");
                    }

                    System.out.println("Bam phim 1 tu Menu de xem lai danh sach");
                    break;

                case 3:
                    System.out.println("\n--- TIM KIEM DIEM ---");
                    System.out.println("Nhap diem can tim: ");
                    double searchScore = Double.parseDouble(scanner.nextLine());

                    int index = -1;

                    if (isSorted) {
                        System.out.println("Ban da sap xep diem, se su dung tim kiem nhi phan!");
                        index = binarySearch(diemSo, searchScore,isAscending);
                    } else {
                        System.out.println("Ban chua sap xep diem, se su dung tim kiem tuan tu!");
                        index = linearSearch(diemSo, searchScore);
                    }

                    if (index != -1) {
                        System.out.println("Tim thay diem " + searchScore + " tai vi tri: " + index);
                    } else {
                        System.out.println("Khong tim thay diem " + searchScore + " trong danh sach!");
                    }
                    break;

                case 4:
                    System.out.println("\n--- THONG KE DIEM ---");
                    double max = diemSo[0];
                    double min = diemSo[0];
                    double sum = 0;
                    double avgScore = diemSo[0];
                    for (int i = 0; i < n; i++) {
                        if (diemSo[i] > max) {
                            max = diemSo[i];
                        } else if (diemSo[i] < min) {
                            min = diemSo[i];
                        }
                    }
                    for (int i = 0; i < diemSo.length; i++) {
                        sum += diemSo[i];
                    }
                    
                    int count = 0;
                    for(int i=0;i<avgScore;i++){
                        if(diemSo[i]>avgScore){
                            count++;
                        }
                    }
                    avgScore = sum / n;
                    System.out.println("Max diem: " + max);
                    System.out.println("Min diem: " + min);
                    System.out.println("Avg diem: " + avgScore);
                    System.out.println("Co " + count + " sinh vien co diem tren trung binh!");
                    break;
                case 5:
                    System.out.println("Cam on ban da su dung chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai!");
                    break;
            }
        } while (choice != 5);
    }

    public static void bubbleSort(double[] arr, boolean isAscending) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                boolean needSwap = false;

                if (isAscending && arr[j] > arr[j + 1]) {
                    needSwap = true;
                }
                if (!isAscending && arr[j] < arr[j + 1]) {
                    needSwap = true;
                }
                if (needSwap) {
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static int binarySearch(double[] arr, double searchScore,boolean isAscending) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == searchScore) {
                return mid;
            }
            if (isAscending) {
                if (arr[mid] < searchScore) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            } else {
                if (arr[mid] > searchScore) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    public static int linearSearch(double[] arr, double searchScore) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == searchScore) {
                return i;
            }
        }
        return -1;
    }
}
