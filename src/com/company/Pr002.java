package com.company;
//Возникновение исключительной ситуации  без обработки при помощи try и catch
public class Pr002 {
    public static void main(String[] args) {
        int[] nums = new int[4];
        System.out.println("Перед генирацией исключения");
        nums[7] = 10;
        System.out.println("Не отображаеться при возникновении исключения");
        System.out.println("Индекс за пределами массива");
        System.out.println("Выполняется после оператора catch");
    }
}
