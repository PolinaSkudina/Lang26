public class Pair <T,V extends  T> {
    T first;
    V second;
    Pair(T a, V b) {
        first = a;
        second = b;
    }
    void showType() {
        System.out.println("Тип Т: " + first.getClass().getName());
        System.out.println("Тип V: " + second.getClass().getName());
    }
    void test() {
        System.out.println("Результат сравнения значений: " + first.equals(second));
    }
}
