package com.company;

//Генерация исключений "вручную"
public class pr009{
    public static void main(String[] args) {
        try {
            System.out.println("Перед генерацией исключения");
            throw new ArithmeticException();
        }
        catch (ArithmeticException exc) {
            System.out.println("Перехват исключения, сгенерированного \"вручную\"");
        }
        System.out.println("Продолжение работы программы после обработки исключения");

    }
}
