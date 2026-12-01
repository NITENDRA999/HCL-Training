package HclTranning;

import java.util.ArrayList;
import java.util.List;

class Animal {
}

class Dog extends Animal {
}

public class Stackoverflow {
    public static void main(String[] args) {
//        Animal obj = new Animal();
//
//        Dog d = (Dog) obj;  // ClassCastException
        List<Integer> list = new ArrayList<>();
        try {
            int n = list.get(15);
        }
//        catch (IndexOutOfBoundsException e) {
//            throw new RuntimeException(e.getMessage());
//        }
        finally {
            System.out.println("finally block");
        }
    }
}



