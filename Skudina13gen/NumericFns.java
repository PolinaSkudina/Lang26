public class NumericFns<T extends Number> {
    T num;
    NumericFns(T n) {
        num = n;
    }
    //Вычисление обратной велечины значения
    double obrV() {
        return 1/num.doubleValue();
    }
    //Возвращение дробной части значения
    double drV() {
        return num.doubleValue() - num.intValue();
    }
}
