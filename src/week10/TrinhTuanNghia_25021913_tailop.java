package week10;

import java.util.Scanner;

public class TrinhTuanNghia_25021913_tailop {

    // Lớp lưu kết quả (max, min) của một đoạn
    static class Result {
        int max;
        int min;

        Result(int max, int min) {
            this.max = max;
            this.min = min;
        }
    }

    // Tìm max, min của đoạn a[left..right] theo phương pháp chia để trị
    static Result findMaxMin(int[] a, int left, int right) {
        // Trường hợp cơ sở 1: đoạn có 1 phần tử
        if (left == right) {
            return new Result(a[left], a[left]);
        }

        // Trường hợp cơ sở 2: đoạn có 2 phần tử
        if (right == left + 1) {
            if (a[left] > a[right]) {
                return new Result(a[left], a[right]);
            } else {
                return new Result(a[right], a[left]);
            }
        }

        // Chia: tách đoạn làm hai nửa
        int mid = (left + right) / 2;

        // Trị: giải quyết từng nửa
        Result leftRes = findMaxMin(a, left, mid);
        Result rightRes = findMaxMin(a, mid + 1, right);

        // Kết hợp: lấy max của hai max, min của hai min
        int max = Math.max(leftRes.max, rightRes.max);
        int min = Math.min(leftRes.min, rightRes.min);
        return new Result(max, min);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so phan tu n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("n phai lon hon 0!");
            return;
        }

        int[] a = new int[n];
        System.out.println("Nhap " + n + " phan tu cua day so:");
        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }

        Result res = findMaxMin(a, 0, n - 1);

        System.out.println("Gia tri lon nhat (max): " + res.max);
        System.out.println("Gia tri nho nhat (min): " + res.min);

        sc.close();
    }
}
