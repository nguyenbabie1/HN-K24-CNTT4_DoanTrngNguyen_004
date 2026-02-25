package Cau1;

import java.util.Scanner;

public class ChuanHoaHoTen {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.print("Nhập họ tên: ");
        String input = sc.nextLine();
        //xóa khoảng trắng rồi chuyển về chữ thường
        input = input.trim().toLowerCase().replaceAll("\\s+", " ");
        //tách các chữ
        String[] words = input.split(" ");
        //chuẩn hóa họ và tên sau khi nhập
        StringBuilder chuanHoa = new StringBuilder();
        for (String word : words) {
            chuanHoa.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1))
                    .append(" ");
        }
        //tạo tên username
        String tenChinh = words[words.length - 1];
        StringBuilder username = new StringBuilder();
        username.append(Character.toUpperCase(tenChinh.charAt(0)))
                .append(tenChinh.substring(1));

        for (int i = 0; i < words.length - 1; i++) {
            username.append(Character.toUpperCase(words[i].charAt(0)));
        }
        //in kết quả
        System.out.println("Tên chuẩn:"+ chuanHoa.toString());
        System.out.println("Username:"+ username.toString());
    }
}
