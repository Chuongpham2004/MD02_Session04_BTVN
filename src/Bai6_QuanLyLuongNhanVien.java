import java.util.Scanner;
public class Bai6_QuanLyLuongNhanVien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập số lượng nhân viên: ");
        int soLuong = Integer.parseInt(scanner.nextLine());

        double[] salaries = new double[soLuong];

        for (int i = 0; i < soLuong; i++) {
            System.out.println("Nhap luong nhan vien thu " + (i + 1) + ": ");
            salaries[i] = Double.parseDouble(scanner.nextLine());
        }
        boolean isAscendingGlobal = true;
        boolean isSorted = true;
        int choice = 0;
        do {
            System.out.println("--- QUAN LY LUONG NHAN VIEN ---");
            System.out.println("1. Xem danh sach luong");
            System.out.println("2. Sap xep luong");
            System.out.println("3. Tim kiem luong cu the");
            System.out.println("4. Thong ke luong");
            System.out.println("5. Thoat");
            System.out.println("Lua chon cua ban: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Danh sach luong nhan vien: ");
                    for (int i = 0; i < salaries.length; i++) {
                        System.out.println("Nhan vien " + (i + 1) + ": " + salaries[i]);
                    }
                    break;
                case 2:
                    System.out.println("Sap xep luong theo thu tu tang dan (1) hay giam dan (2)?");
                    int sortChoice = Integer.parseInt(scanner.nextLine());
                    boolean isAscending = sortChoice == 1;
                    bubbleSort(salaries, isAscending);
                    if (isAscending) {
                        System.out.println("Da sap xep luong tang dan.");
                    } else {
                        System.out.println("Da sap xep luong giam dan.");
                    }
                    break;
                case 3:
                    System.out.println("Nhap luong can tim: ");
                    double searchSalary = Double.parseDouble(scanner.nextLine());
                    int index  = -1;
                    if(isSorted) {
                        System.out.println("Ban da sap xep luong. Tim kiem se su dung Binary Search");
                        index = binarySearch(salaries, searchSalary, isAscendingGlobal);
                    }else{
                        System.out.println("Ban chua sap xep luong. Tim kiem se su dung Linear Search");
                        index = linearSearch(salaries, searchSalary);
                    }

                    if (index != -1) {
                        System.out.println("Tim thay luong " + searchSalary + " tai vi tri: " + index);
                    }else{
                        System.out.println("Khong tim thay luong " + searchSalary + " trong danh sach!");
                    }
                    break;
                case 4:
                    double tongLuong = 0;
                    double luongTrungBinh = 0;
                    double maxLuong = salaries[0];
                    double minLuong = salaries[0];
                    int count = 0;
                    for (int i = 0; i < salaries.length; i++) {
                        tongLuong += salaries[i];
                    }

                    luongTrungBinh = tongLuong / salaries.length;
                    for (int i = 0; i < salaries.length; i++) {
                        if (salaries[i] > maxLuong) {
                            maxLuong = salaries[i];
                        } else if (salaries[i] < minLuong) {
                            minLuong = salaries[i];
                        }
                    }
                    for (int i = 0; i < salaries.length; i++) {
                        if (salaries[i] > luongTrungBinh) {
                            count++;
                        }
                    }


                    System.out.println("Tong luong: " + tongLuong);
                    System.out.println("Luong trung binh: " + luongTrungBinh);
                    System.out.println("Luong cao nhat: " + maxLuong);
                    System.out.println("Luong thap nhat: " + minLuong);
                    System.out.println("So luong nhan vien co luong cao hon trung binh: " + count);
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh. Cam on ban da su dung!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    break;


            }
        } while (choice != 5)
                ;
    }

    public static void bubbleSort(double[] salaries, boolean isAscending) {
        for (int i = 0; i < salaries.length - 1; i++) {
            for (int j = 0; j < salaries.length - i - 1; j++) {
                boolean needSwap = false;
                //truoc lon hon sau thi la tang dan
                if (isAscending && salaries[j] > salaries[j + 1]) {
                    needSwap = true;
                }
                //truoc be hon sau thi la giam dan
                if (!isAscending && salaries[j] < salaries[j + 1]) {
                    needSwap = true;
                }
                if (needSwap) {
                    double temp = salaries[j];
                    salaries[j] = salaries[j + 1];
                    salaries[j + 1] = temp;
                }
            }
        }
    }

    public static int linearSearch(double[] salaries, double searchSalary) {
        for (int i = 0; i < salaries.length; i++) {
            if (salaries[i] == searchSalary) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(double[] salaries, double searchSalary, boolean isAscending) {
        int low = 0;
        int high = salaries.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (salaries[mid] == searchSalary) {
                return mid;
            }
            if (isAscending && salaries[mid] < searchSalary) {
                low = mid + 1;
            }
            if (!isAscending && salaries[mid] > searchSalary) {
                high = mid - 1;
            }
        }
        return -1;
    }
}
