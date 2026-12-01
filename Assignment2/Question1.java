package HclTranning.Assignment2;

import java.util.*;

class Question1 {
    public static void main(String args[]) {
        List<String> al = new ArrayList<>();

        al.add("Amit");
        al.add("Rahul");
        al.add("Rohit");
        al.add("Ankit");
        al.add("Sumit");

        System.out.println(al);
        System.out.println(al.get(2));

        al.set(1, "Vijay");
        System.out.println(al);

        al.remove("Rohit");
        System.out.println(al);

        System.out.println(al.contains("Amit"));
        System.out.println(al.size());
    }
}