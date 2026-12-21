class A {

}
class B extends A {

}
class C extends A {

}
class D {

}
public class Pr13 {
    public static void main(String[] args) {
        /*
        //Обобщение
        Gen<Integer> iOb;
        //Созданеи обьекта Gen<Integer>
        iOb = new Gen<Integer>(88);
        //Отображен тип данных, испоьзуемых iOb
        iOb.showType();
        //Получаем значение iOb
        int v = iOb.getOb();
        System.out.println("Значение из iOb: " + v);
        System.out.println();

        //Создание объекта Gen<String>
        Gen<String> strOb = new Gen<String>("Проверка работы обобщения");
        //Отображен тип данных, используемых strOb
        strOb.showType();
        //Получаем значение strOb
        String str = strOb.getOb();
        System.out.println("Значение: " + str);

        System.out.println("\n\n");
        //Создаем новые объекты
        TwoGen<Integer, String> tgObj = new TwoGen<Integer,String>(88, "Обобщения");
        //Отображение типов
        tgObj.showTypes();
        int v1 = tgObj.getOb1();
        System.out.println("Значение 1: " + v1);
        String str1 = tgObj.getOb2();
        System.out.println("Значение 2: " + str1);

        //Создаем обьект типа Integer
        NumericFns<Integer> iOb = new NumericFns<Integer>(5) ;
        System.out.println("Обратная величина iOb: " + iOb.obrV());
        System.out.println("Дробная часть iOb: " + iOb.drV());
        System.out.println();
        //Создаем обьект типа Double
        NumericFns<Double> dOb = new NumericFns<Double>(5.5) ;
        System.out.println("Обратная величина dOb: " + dOb.obrV());
        System.out.println("Дробная часть dOb: " + dOb.drV());
        System.out.println("\n\n");
        // Ошибочное использование типа данных String:
        //NumericFns<String> strOb = new NumericFns<String>("Нверное использование типа \"String\"")
        Pair<Integer, Integer> x = new Pair<Integer, Integer>(1,1);
        x.showType();
        x.test();
        System.out.println("\n\n");
        Pair<Number, Double> y = new Pair<Number, Double>(1,1.0);
        y.showType();
        y.test();
        System.out.println("\n\n");
        Pair<String, String> str = new Pair<String, String>("","Строка");
        str.showType();
        str.test();
        System.out.println("\n\n");

        //Использование подстановочного знака в методе NumericFns1.absEqual(...)
        NumericFns1<Integer> iOb1 = new NumericFns1<Integer>(6);
        NumericFns1<Double> dOb1 = new NumericFns1<Double>(-6.0);
        NumericFns1<Long> lOb1 = new NumericFns1<Long>(5L);
        System.out.println("Сравнение iOb1 и dOb1: ");
        if (iOb1.absEqual(dOb1))
            System.out.println("Абстрактные значения одинаковы");
        else
            System.out.println("Абстрактные значения отличаются");
        System.out.println();
        System.out.println("Сравнение iOb1 и lOb1: ");
        if (iOb1.absEqual(lOb1))
            System.out.println("Абстрактные значения одинаковы");
        else
            System.out.println("Абстрактные значения отличаются");
        System.out.println();


        A a = new A();
        B b = new B();
        C c = new C();
        D d = new D();

        Gen<A> w = new Gen<A>(a);
        Gen<B> w1 = new Gen<B>(b);
        Gen<C> w2 = new Gen<C>(c);
        Gen<D> w3 = new Gen<D>(d);

        test(w);
        test(w1);
        test(w2);
        //Вызов метода test с параметром w3 не запускается, так как обьект w3 не относится к классу, с ограниченным типом данных (<? extends A>)
        //test(w3);

        //Для установления верхней граници аргумента с подстановочным знаком используется extends:
        // <? extends суперкласс>
        //Для нижней границы используется super:
        //<? super подкласс>

        Integer[] nums = {1, 2, 3, 4, 5};
        Integer[] nums2 = {1, 2, 3, 4, 5};
        Integer[] nums3 = {1, 2, 7, 4, 5};
        Integer[] nums4 = {1, 2, 7, 4, 5, 6};
        //Попарная проверка массивов на эквивалентность
        if (arraysEqual(nums, nums))
            System.out.println("nums совпадает с nums");
        if (arraysEqual(nums, nums2))
            System.out.println("nums совпадает с nums2");
        if (arraysEqual(nums, nums3))
            System.out.println("nums совпадает с nums3");
        if (arraysEqual(nums, nums4))
            System.out.println("nums совпадает с nums4");
        //проверка сравнения с массивом значений Double
        Double[] dvals = {1.0, 2.0, 3.0, 4.0, 5.0};
        //if(arraysEqual(nums, dvals)) - тип Double е являеться дочерним для Integer
        //  System.out.println("nums овпадает с dvals");


        Summation ob = new Summation(4.0);
        System.out.println("Сумма целых чисел от 0 до 4: " + ob.getSum());


        Integer[] x = {1,2,3};
        Test_contain<Integer> ob = new Test_contain<Integer>(x);
        if(ob.contains(2))
            System.out.println("Число 2 содержится в ob");
        if(ob.contains(5))
            System.out.println("Число 5 содержится в ob");
        //Применение метода с типом данных Double не пройдет компиляцию
        //if (ob.contains(2.0))
            //System.out.println("Число 2.0 содержится в ob");


        Integer[] iStore = new Integer[10];
        GenQueue<Integer> q = new GenQueue<Integer>(iStore);
        Integer iVal;
        System.out.println("Демонстрация работы очереди элементов Integer");
        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("Добавляем " + i + " в очередь q");
                q.put(i);
            }
        } catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            for (int i = 0; i < 5; i++) {
                iVal = q.get();
                System.out.println("Получение элемента Integer из очереди q: ");
                System.out.println(iVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
        System.out.println();
        //Очередь из элементов Double
        Double[] dStore = new Double[10];
        GenQueue<Double> q2 = new GenQueue<Double>(dStore);
        Double dVal;
        System.out.println("Демонстрация работы очереди элементов Double");
        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("Добавляем " + (double)i/2 + " в очередь q");
                q2.put((double)i/2);
            }
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            for (int i = 0; i < 5; i++) {
                dVal = q2.get();
                System.out.print("Получение элемента Integer из очереди q: ");
                System.out.println(dVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }

        String[] strStore = new String[10];
        GenQueue<String> q3 = new GenQueue<String>(strStore);
        String strVal;
        String str = "строка ";
        System.out.println("Демонстрация работы очереди элементов String");
        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("Добавляем " + str + i + " в очередь q3");
                q3.put(str +i);
            }
        } catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            for (int i = 0; i < 5; i++) {
                strVal = q3.get();
                System.out.print("Получение элемента String из очереди q3: ");
                System.out.println(strVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
        System.out.println();




        Gen<Integer> iOb;
        //Созданеи обьекта Gen<Integer>
        iOb = new Gen<Integer>(88);
        //Отображен тип данных, испоьзуемых iOb
        iOb.showType();
        //Получаем значение iOb
        int v = iOb.getOb();
        System.out.println("Значение из iOb: " + v);
        System.out.println();

        //Создание объекта Gen<String>
        Gen<String> strOb = new Gen<String>("Проверка работы обобщения");
        //Отображен тип данных, используемых strOb
        strOb.showType();
        //Получаем значение strOb
        String str = strOb.getOb();
        System.out.println("Значение: " + str);

        //Cоздание низкоуровнего объекта класса Gen
        Gen raw = new Gen(98.9);
        double d = (Double) raw.getOb();
        System.out.println("Значение d: " + d);

        //Пример неправильного использования типов при использовании низкоуровневого объекта:
        //int i = (Integer) raw.getOb();
        strOb = raw;
       // String str1 = strOb.getOb();
        raw = iOb;
        int i1 = (Integer) raw.getOb();
       // d = (Double) raw.getOb();
       
         */
    }

    //метод для демонстрации использования обобщенных методов
    static <T extends Comparable<T>, V extends T> boolean arraysEqual(T[] x, V[] y) {
        if (x.length != y.length) return false;
        for (int i = 0; i < x.length; i++)
            if (!x[i].equals((y[i])))
                return false;
        return true;

    }

    //метод для демонстрации ограничений типов с использование  подстановочного знака
    static void test(Gen<? extends A> o) {
        System.out.println("Тип объекта совместим с классом A");
    }
}