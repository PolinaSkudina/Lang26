public class GenQueue <T> implements IGenQ <T> {
    private T[] q;
    private  int putloc, getloc;
    //Конструктор
    public GenQueue (T[] aRef) {
        q = aRef;
        putloc = getloc = 0;
    }
    //Реализация метода put()
    public  void put(T obj) throws  QueueFullException {
        if(putloc==q.length)
            throw new QueueFullException(q.length);
        q[putloc++] = obj;
    }
    //Реализация метода get
    public T get() throws QueueEmptyException {
        if(getloc==putloc) throw new QueueEmptyException();
        return q[getloc++];
    }
}
