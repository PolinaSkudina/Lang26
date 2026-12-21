public class Test_contain <T> implements Containment <T> {
    T[] arrayRef;
    Test_contain(T[] o) {
        arrayRef = o;
    }
    //Реализация метода contains
    public boolean contains(T o) {
        for(T x: arrayRef)
            if(x.equals(o))
                return true;
        return false;
    }
}
