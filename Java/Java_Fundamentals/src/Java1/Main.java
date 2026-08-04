package Java1;

import java.util.Scanner;

public class Main {
    private static int sum(int a, int b) {
        return a + b;
    }


    public static void main() {
        Scanner scan = new Scanner(System.in);

//        String nama = "delvin";
//        String alamat = "rumah sendiri";
//        int umur = 18;
//
//        Java1.Main2 main2 = new Java1.Main2();
//        System.out.println("Hello " + main2.showMyProfile("Hobby saya berenang dan tidur"));
//
//        System.out.println("Halo nama saya " + nama + " saya tinggal di " + alamat + " umur saya " + umur);
//
//        System.out.println("ayo ditambah umurnya dengan 20 jadi berapa? " + sum(umur, 20));

//        int val = 2;
//        for (int i = 0; i < 5; i++) {
//            System.out.print(val + " ");
//            val = val * 2;
//        }

        int arr[] = {6,6,5,9,2};
        int i, j, temp;

        for (i = 0; i < arr.length; i++) {
            for (j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println();


    }
}
