package Cau2;

public class ChenPhanTuMang {
    public static void ChenPhanTuMang(int[] arr, int index, int x) {
        int n = arr.length;
        int i;
        //dịch sang phải về index
        for (i = n - 1; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        //chèn giá trị mới củ index
            arr[index]= x;
        }

    public static void main(String[] args){
            int[] arr = {10,20,30,40,50};
            int index = 1;
            int x = 99;

        ChenPhanTuMang(arr,index,x);

        //in kết quả
        for(int num : arr){
            System.out.printf("%d\t",num);
        }
    }
}
