package HclTranning.Assignment2;

import java.util.*;

class Question2 {
    public static void main(String args[]) {
        Set<Integer> s1 = new HashSet<Integer>();
        Set<Integer> s2 = new HashSet<Integer>();

        s1.add(10);
        s1.add(20);
        s1.add(30);
        s1.add(40);

        s2.add(30);
        s2.add(40);
        s2.add(50);
        s2.add(60);

        System.out.println(s1);
        System.out.println(s2);

        Set<Integer> s3 = new HashSet<Integer>(s1);
        s3.addAll(s2);
        System.out.println("Union: " + s3);

        Set<Integer> s4 = new HashSet<Integer>(s1);
        s4.retainAll(s2);
        System.out.println("Intersection: " + s4);

        Set<Integer> s5 = new HashSet<Integer>(s1);
        s5.removeAll(s2);
        System.out.println("Difference: " + s5);
    }
}
