package deque;

import java.util.Comparator;

public class MaxArrayDeque<T> extends ArrayDeque<T> {

    private Comparator comp;

    public MaxArrayDeque(Comparator<T> C) {
        this.comp = C;
    }

    public T max() {
        if (size() == 0) {
            return null;
        } else {
            T maximum = this.get(0);
            for (int i = 0; i < size(); i++) {
                if (comp.compare(maximum, this.get(i)) < 0) {
                    maximum = this.get(i);
                }
            }
            return maximum;
        }
    }

    public T max(Comparator<T> c) {
        if (size() == 0) {
            return null;
        } else {
            T maximum = this.get(0);
            for (int i = 0; i < size(); i++) {
                if (c.compare(maximum, this.get(i)) < 0) {
                    maximum = this.get(i);
                }
            }
            return maximum;
        }
    }
}
