package Lec6_ArrayList;

import java.util.Scanner;
import java.util.Arrays;

public class MangSoNguyen {
    public static void hienThi(int[] a) {
        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
    public static void daoNguoc(int[] a) {
        for (int i = 0; i < a.length / 2; i++) {
            int temp = a[i];
            a[i] = a[a.length - 1 - i];
            a[a.length - 1 - i] = temp;
        }
    }
    public static void hienThiSoChan(int[] a) {
        for (int x : a) {
            if (x % 2 == 0) {
                System.out.print(x + " ");
            }
        }
        System.out.println();
    }
    public static int tongChiaHet3Va5(int[] a) {
        int sum = 0;
        for (int x : a) {
            if (x % 3 == 0 && x % 5 == 0) {
                sum += x;
            }
        }
        return sum;
    }
    public static void sapXepTang(int[] a) {
        Arrays.sort(a);
    }
    public static void sapXepGiam(int[] a) {
        Arrays.sort(a);
        for (int i = 0; i < a.length / 2; i++) {
            int temp = a[i];
            a[i] = a[a.length - 1 - i];
            a[a.length - 1 - i] = temp;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so phan tu cua mang: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }
        System.out.println("a) Mang ban đau:");
        hienThi(a);
        daoNguoc(a);
        System.out.println("b) Mang sau khi đao:");
        hienThi(a);
        System.out.println("c) Cac so chan:");
        hienThiSoChan(a);
        System.out.println("d) Tong chia het cho 3 va 5: "
                + tongChiaHet3Va5(a));
        sapXepTang(a);
        System.out.println("e) Mang tang dan:");
        hienThi(a);
        sapXepGiam(a);
        System.out.println("f) Mang giam dan:");
        hienThi(a);
    }

}
