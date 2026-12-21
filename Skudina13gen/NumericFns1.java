public class NumericFns1 <T extends Number>{
    T num;
    NumericFns1(T n) {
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
    //сравнение абсолютных значений объектов
    boolean absEqual(NumericFns1<?> ob) {
        if (Math.abs(num.doubleValue()) == Math.abs(ob.num.doubleValue()))
            return  true;
        return false;
    }
}


