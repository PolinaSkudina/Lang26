public class Gen <T> {
    T ob;
    //Конструктор объекта обобщенного типа
    Gen(T o) {
        ob = o;
    }
    //Методы обобщенного класса
    //Возврат объекта
    T getOb() {
        return ob;
    }
    //Отображение типа Т
    void showType() {
        System.out.println("Тип Т: " + ob.getClass().getName());
    }
}
