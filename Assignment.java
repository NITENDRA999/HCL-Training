package HclTranning;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Assignment {
    public static void main(String[] args) throws IOException {

        File file1 = new File("xyz.txt");
        var n = 10;
        var name = "nitendra";

        FileWriter fileWriter1 = new FileWriter(file1);

        fileWriter1.write("hello ");
        fileWriter1.append("world");

        fileWriter1.close();


        FileWriter fw1 = new FileWriter("abc.txt");

        fw1.write("hello");
        fw1.append(" got it");
        fw1.close();
    }
}