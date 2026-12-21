package com.company;
//Повторная генерация исключений
public class Main {
    public static void main(String[] args) {
        try {
            pr010.genException();
        }
        catch(ArrayIndexOutOfBoundsException exc) {
            System.out.println("Перехват исключения, сгенерированного методом genException()");
            System.out.println(exc.toString() + " " + exc.getMessage());
            exc.printStackTrace();
            System.out.println("программа работает дальше");
        }
        catch (Throwable exc) {
            exc.toString();
        }
    }
}
