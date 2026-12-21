package com.company;
//Применнеие вложенных блоков try{}
public class pr008 {
    public static void main(String[] arts) {
        int[] arr1 = {4, 8, 16, 32, 64, 128, 256, 512};
        int[] arr2 = {2, 0, 4, 4, 0, 8};
        try {
            for (int i = 0; i < arr1.length; i++) {
                try {
                    System.out.println(arr1[i] + " / " + arr2[i] + " : " + arr1[i] / arr2[i]);
                } catch (ArithmeticException exc) {
                    System.out.println("Попытка деления на 0");
                }
            }
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Выход индексов за границы массива");
            System.out.println("Завершение работы программы");
        }
    }
}
