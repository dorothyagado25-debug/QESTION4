
import javax.lang.model.element.Element;

final class FuncList {
    private final Element head;
    public static final FuncList EMPTY = new FuncList(null);

    private FuncList(Element head) {
        this.head = head;
    }

    public int head() {
        if (head == null) {
            throw new java.util.NoSuchElementException("head on empty list");
        }
        return head.item;
    }

    public FuncList tail() {
        if (head == null) {
            throw new java.util.NoSuchElementException("tail on empty list");
        }
        return new FuncList(head.next);
    }

    public FuncList cons(int item) {
        Element newHead = new Element(item, this.head) {};
        return new FuncList(newHead);
    }

    @Override
    public String toString() {
        return "[" + (head == null ? "" : head) + "]";
    }
}


