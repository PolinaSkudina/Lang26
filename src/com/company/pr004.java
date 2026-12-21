package com.company;

class ExcMeth {
    static void genException() {
        int[] nums = new int[4];
        System.out.println("Перед генерацией исключения");
        nums[7] = 10;
        System.out.println("Не отображается при возникновении исключения");
    }
}
public class pr004 {
    public static void main(String[] args) {
        try {
            ExcMeth.genException();
            System.out.println("Не отображается при возникновении исключения");
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Индекс за пределами границ массива");
        }
        System.out.println("Выполняется после оператора catch");
    }
}