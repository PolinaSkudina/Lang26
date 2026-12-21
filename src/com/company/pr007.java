package com.company;
//Перехват подклассов исключений
public class pr007 {
    public static void main(String[] arts) {
        int[] arr1 = {4, 8, 16, 32, 64, 128, 256, 512};
        int[] arr2 = {2, 0, 4, 4, 0, 8};
        for (int i = 0; i < arr1.length; i++) {
            try {
                System.out.println(arr1[i] + " / " + arr2[i] + " : " + arr1[i] / arr2[i]);
            }
            catch (ArrayIndexOutOfBoundsException exc) {
                System.out.println("Выход индекса за границу массива arr2");
            }
            catch (Throwable exc) {
                System.out.println("Возникло исключение, не относящееся к классу ArrayIndexOutOfBoundsException");
            }
        }
    }
}