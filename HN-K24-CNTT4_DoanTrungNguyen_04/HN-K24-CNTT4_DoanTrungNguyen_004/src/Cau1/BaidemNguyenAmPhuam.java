package Cau1;

import java.util.Scanner;
public class BaidemNguyenAmPhuam {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        //nhập chuỗi
        System.out.println("Nhập chuỗi:");
        String text = sc.nextLine().toLowerCase();

        //khai báo
        int NguyenAm = 0;
        int PhuAm = 0;
        int i;

        //vòng lặp kiểm tra
        for(i = 0; i< text.length();i++){
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch =='a'||ch =='e'||ch =='i'||ch =='o'||ch =='u') {
                    NguyenAm++;
                } else {
                    PhuAm++;
                }
            }
        }

        //kiểm tra nguyên âm - phụ âm
        if (NguyenAm > PhuAm) {
            System.out.println("Nguyên âm nhiều hơn(Nguyên âm: "
                    + NguyenAm + ",Phụ âm:" + PhuAm + ")");
        } else if (PhuAm > NguyenAm) {
            System.out.println("Phụ âm nhiều hơn(Nguyên âm: "
                    + NguyenAm + ",Phụ âm:" + PhuAm + ")");
        } else {
            System.out.println("Bằng nhau");
        }
        sc.close();

        }
    }

