//Создание класса с обобщенным конструктором
public class Summation {
    private int sum;
    //Обобщенный конструктор
    <T extends Number> Summation(T arg) {
        sum = 0;
        for (int i = 0; i < arg.intValue(); i++)
            sum += i;
    }
    int getSum() {
        return sum;
    }
}
