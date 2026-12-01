package HclTranning.Assignment2;

import java.util.*;

//class test {
//    public void show(Object o) {
//        System.out.println("object class");
//    }
//
//    public void show(String s) {
//        System.out.println("String class");
//    }
//
//    public void show(int i) {
//        System.out.println("Integer class");
//    }
//
//}

class Question3 {
    public static void main(String args[]) {
        System.out.println(check());
    }

    static public int check() {
        try {
            System.out.println("try block");
            return 10;
        } catch (NumberFormatException e) {

        } catch (Exception e) {
            System.out.println("catch block");
            return 20;
        }
        return 40;
    }
}
