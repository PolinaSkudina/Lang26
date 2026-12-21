public class QueueFullException  extends Exception {
    int size;
    QueueFullException(int s) {
        size = s;
    }
    public String toString() {
        return "\nочередь переполнена, максимальный размер очереди -" + size + " элементов.";
    }
}

