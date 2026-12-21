package com.company;

public class pr003 {
    public static void main(String[] args) {
        int[] nums = new int[4];
        try {
            System.out.println("Перед генерацией исключения");
            nums[7] = 10;
            System.out.println("Не отображается при возникновении исключения");
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Индекс за пределами границ массива");
        }
        System.out.println("Выполняется после оператора catch");
    }
}
