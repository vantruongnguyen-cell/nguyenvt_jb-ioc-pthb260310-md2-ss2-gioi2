package BaiTapVeNha_Session2;

import java.util.Scanner;

public class BaiGioi2 {
    static void main() {
        int canh1, canh2, canh3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập cạnh 1: ");
        canh1 = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập cạnh 2: ");
        canh2 = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập cạnh 3: ");
        canh3 = Integer.parseInt(sc.nextLine());

        if (canh1 + canh2 <= canh3 || canh1 + canh3 <= canh2 || canh2 + canh3 <= canh1) {
            System.out.println("Ba cạnh không tạo thành tam giác");
        } else {
            if (canh1 == canh2 && canh1 == canh3) {
                System.out.println("Đây là tam giác đều");
            }
            else if (canh1 == canh2 || canh1 == canh3 || canh2 == canh3) {
                System.out.println("Đây là tam giác cân");
            }
            else if (Math.pow(canh1, 2) + Math.pow(canh2, 2) == Math.pow(canh3, 2) || Math.pow(canh1, 2) + Math.pow(canh3, 2) == Math.pow(canh2, 2) || Math.pow(canh2, 2) + Math.pow(canh3, 2) == Math.pow(canh1, 2)) {
                System.out.println("Đây là tam giác vuông");
            }
            else
                System.out.println("Đây là tam giác thường");
        }
    }
}
