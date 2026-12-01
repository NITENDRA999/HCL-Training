package HclTranning.collection;

import java.util.ArrayList;
import java.util.List;

public class A {
    static class B<T> {
        private T a;

        B(T a) {
            this.a = a;
        }

        T result() {
            return a;
        }
    }

    public static void main(String[] args) {
        B<Integer> b = new B<>(10);
        System.out.println(b.a);
        List<Integer> list = new ArrayList<>();
    }
    
}
