import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Pr14 {
    public static void main(String[] args) {
        //использование лямбда-выражений для создания переменных, относящихся к функциональному интерфейсу Func1
        /*
        Func1 f = (n) -> 1.0/n;
        System.out.println("Значение f: " + f.function(10));
        Func1 f2 = (n) -> 25 + n;
        System.out.println("Значение f2: " + f2.function(25));


        List<String> list1 = new ArrayList<>();
        TipCalculator3 names1 = new TipCalculator3();
        list1 = names1.addPerson(list1, "Андрей");
        list1 = names1.addPerson(list1, "Сергей");
        list1 = names1.addPerson(list1, "Павел");
        list1 = names1.addPerson(list1, "Антон");
        list1 = names1.addPerson(list1, "Игорь");
        System.out.println(names1.getTipPercentage(list1));
        System.out.println(list1);
        list1 = names1.addPerson(list1, "Наталья");
        System.out.println(names1.getTipPercentage(list1));
        System.out.println(list1);



        List<String> plan1 = new ArrayList<>();
        plan1.add("Искитим");
        plan1.add("Бердск");
        plan1.add("Линёво");
        System.out.println("План №1: " + plan1);
        //Создание функции, которая должна возвращать новую версию плана
        List<String> plan2 = reschedule(plan1, "Черепаново", "Линёво");
        System.out.println("План №2: " + plan2);
        System.out.println("План №1: " + plan1);


        //Подсчет общего времени гонки, за исключением времени прогревочного круга
        //Создаем список результатов по каждому кругу
        ArrayList<Double> lapTimes = new ArrayList<>();
        lapTimes.add(31.0);
        lapTimes.add(20.9);
        lapTimes.add(21.1);
        lapTimes.add(21.3);
        //Выводим общее время
        System.out.printf("Общее время: %.1fсек\n", totalTime(lapTimes));
        System.out.printf("Среднее время: %.1fсек\n", avgTime(lapTimes));
        //Изменять можем только локальные объекты внутри каждой функции
    }


    //Реализация функции tatolTime, меняющее содержимое списка lapTimes
    static  double totalTime(List<Double> lapTimes) {
        lapTimes.remove(0);
        double sum = 0;
        for(double x : lapTimes) {
            sum += x;
        }
        return  sum;
    }


    static  double avgTime(List<Double> lapTimes) {
        double time = totalTime(lapTimes); //!!! Источник ошибки
        int laps = lapTimes.size();
        return time / laps;
    }




    static double totalTime(List<Double> lapTimes) {
        List<Double> withoutWarnUp = new ArrayList<>(lapTimes); //Создание копии списка
        withoutWarnUp.remove(0);
        double sum = 0;
        for(double x : withoutWarnUp) {
            sum += x;
        }
        return  sum;
    }

    static  double avgTime(List<Double> lapTimes) {
        double time = totalTime(lapTimes);
        List<Double> withoutWarmUp = new ArrayList<>(lapTimes); //Создаём копию списка
        withoutWarmUp.remove(0);
        int laps = withoutWarmUp.size();
        return time / laps;
    }

    //Реализация функции, возаращающей новый план без изменения значений в предыдущем плане
    static List<String> reschedule(List<String> plan, String newCity, String beforeCity) {
        int newCityIndex = plan.indexOf(beforeCity);
        //Создание нового списка на базе списка plan, переданного функцией
        List<String> rescheduled = new ArrayList<>(plan);
        rescheduled.add(newCityIndex, newCity);
        return rescheduled;


        Func1 f = (n) -> 1.0/n;
        System.out.println("Значение f: " + f.function(10));
        Func1 f2 = (n) -> 25 + n;
        System.out.println("Значение f2: " + f2.function(25));

        //Объявленеи интерфейсов переменной (ссылки на интерфейсы)
        MyValue myVal;

        //Присваивание интерфейсной переменной ссылки на лямбда-выражение
        myVal = () -> 55.1;
        //Вычисление значения, возращаемого методом относящимся к лямбда-выражению
        System.out.println("Константное значение: " + myVal.egtValue());
        //обьеденяем обьявления интерфейсной переменной и присваеваем ей лямбда-выражения
        MyParamValue myPval = (n) -> n;
        System.out.println("Первое значение параметра: "  + myPval.getValue(2.0));
        System.out.println("Второе значение параметра: "  + myPval.getValue(5.2));
       //неверный возвращаемый тип в лямбда-выражениях не скомпелируется:
        //myVal = () -> "A";
        //неверное количество параметров для данной интерфейсной переменной:
        //myPval = () -> Math.random();


        //Использование трех лямбда-выражений с интерфейсом NumericTest
        NumericTest isFactor = (n, d) -> (n % d) == 0;

        if(isFactor.test(10,2))
            System.out.println("2 - это делитель 10");
        if(!isFactor.test(10,3))
            System.out.println("3 - это не делитель 10");
        System.out.println();

        NumericTest lessThan = (n,m) -> (n<m);

        if(lessThan.test(2, 10))
            System.out.println("2 меньше, чем 10");
        if(lessThan.test(10, 2))
            System.out.println("10 не меньше, чем 2");

        System.out.println();

        NumericTest absEqual = (n,m) -> (n<0 ? -n : n) == (m < 0 ? -m : n);
        if(absEqual.test(4, -4))
            System.out.println("Абсолютное значение 4 и -4 равны");
        if (!absEqual.test(4, -5))
            System.out.println("Абсолютное значение 4 и -5 различны");

        //Определяем, что первая строка - это подстрока второй подстроки
        StringTest isIn = (a,b) -> b.indexOf(a) != -1;
        String str = "Тестовая строка";
        System.out.println("Проверяемая строка: " + str);
        if(isIn.test("стр", str))
            System.out.println("Строка \"стр\" найдена");
        else
            System.out.println("Строка \"стр\" не найдена");
        if(isIn.test("рст", str))
            System.out.println("Строка \"рст\" найдена");
        else
            System.out.println("Строка \"рст\" не найдена");

        //Блочные лямбда-выражения
        NumericFunc smallestF = (n) -> {
            int result = 1;
            n = n  < 0 ? -n :n;
            for (int i=2; i <= n/i; i++)
                if((n% i) ==0) {
                    result = i;
                    break;
                }
            return result;
        };
        System.out.println("Наименьший делитель 12: " + smallestF.func(12));
        System.out.println("Наименьший делитель 11: " + smallestF.func(11));


        //Использование обобщенного функционального интерфейса SomeTest для мравнения переменных
        SomeTest<Integer> isFactor = (n, d) -> (n % d) == 0;
        if(isFactor.test(10, 2))
            System.out.println("2 - делитель 10");
        System.out.println();

        SomeTest<Double> isFactorD = (n, d) -> (n % d) == 0;
        if(isFactorD.test(212.0, 4.0))
            System.out.println("4.0 - делитель 212.0");
        System.out.println();

        SomeTest<String> isIn = (a,b) -> a.indexOf(b) != -1;
        String str = "Тестовая строка";
        System.out.println("Проверяемая строка: " + str);
        if(isIn.test(str, "Тест"))
            System.out.println("Строка \"Тест\" найдена");
        else
            System.out.println("\"Строка \\\"Тест\\\" не найдена\"");

        //Передача лямбда-функции в виде парамметра методу
        //Реверсирование строки
        String inString = "Строка для проверки";
        String outStr;
        System.out.println("Входная строка: " + inString);
        StringFunc reverse = (str1) -> {
            String result = "";
            for (int i =str1.length()-1; i>0; i--)
                result += str1.charAt(i);
            return result;
        };
        outStr =changerStr(reverse, inString);
        System.out.println("Строка после реверсирования: " +outStr);

        //Инверсия

        outStr = changerStr((str1 ) -> {
            String result = "";
            char ch;
            for (int i=0; i<str1.length(); i++){
                ch =str1.charAt(i);
                if(Character.isUpperCase(ch))
                    result += Character.toLowerCase(ch);
                else
                    result += Character.toUpperCase(ch);
            }
            return result;

        }, inString);
        System.out.println("Инверсия регистра: " + outStr);

        //Замена пробелов подчеркиваниями
        outStr = changerStr((str1) -> str.replace(' ','_'), inString);
        System.out.println("Строка, где вместо пробелов подчеркивания: " +outStr);



         */
        boolean result;
        //роверка на то, что число 17 - простое
        result = numTest(MyIntPredicates::isPrime, 17);
        if (result)
            System.out.println("Число 17 - простое");
        //Проверка на четность
        result = numTest(MyIntPredicates::isEven, 12);
        if (result)
            System.out.println("Число 12 - четное");
        //Проверка на знак
        result = numTest(MyIntPredicates::isPositive, 5);
        if (result)
            System.out.println("Число 5 - положительное");

        //Пример со ссылкой на динамический метод (метод экземпляра)
        MyIntNum myNum = new MyIntNum(12);
        MyIntNum myNum2 = new MyIntNum(16);
        IntPredicate ip = myNum::isFactor;
        result = ip.test(3);
        if(result)
            System.out.println("3 является делителем " + myNum.getNum());
        ip = myNum2::isFactor;
        result = ip.test(3);
        if(!result)
            System.out.println("3 не являеться делителем " + myNum2.getNum());
        //Предопределенные функциональные интерфейсы
        //UnaryOperator<T>; метод интерфейса - apply() - один объект типа Т, результат - Т
        //BinaryOperator<T>; метод интерфейса - apply() - два объекта типа Т, результат - Т
        //Consumer<T>; операция применяется к объекту типа Т. Метод accept()
        //Supplier<T>; метод - get(). Результат - Т
        //Function<T, R>; метод - apply(), объект - Т, результат - R
        //Predicate<T>; Проверка объекта типа Т. Результат - boolean. Метод - test()

        Predicate<Integer> isPositive = x -> x > 0;

        System.out.println(isPositive.test(5));   // число 5 - является положительным
        System.out.println(isPositive.test(-3));  // число -3 не является положительным






    }
    //Метод, который принимает в качестве первого парамметра лямбда-функцию
    static String changerStr(StringFunc sf, String s) {
        return sf.func(s);
    }

    //Метод, который принимает в качестве первого парамметра ссылку на статический метод
    static  boolean numTest(IntPredicate p, int v) {
        return p.test(v);
    }
}

