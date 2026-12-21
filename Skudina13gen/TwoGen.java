public class TwoGen <T,V> {
    T ob1;
    V ob2;
    //Конструктор объекта обобщенного типа
    TwoGen(T o1, V o2) {
        ob1 = o1;
        ob2 = o2;
    }
    //Методы обобщенного класса
    //Возврат объектов
    T getOb1() {
        return ob1;
    }
    V getOb2() {
        return ob2;
    }
    //Отображение типа Т и V
    void showTypes() {
        System.out.println("Тип Т: " + ob1.getClass().getName());
        System.out.println("Тип V: " + ob2.getClass().getName());
    }
}
