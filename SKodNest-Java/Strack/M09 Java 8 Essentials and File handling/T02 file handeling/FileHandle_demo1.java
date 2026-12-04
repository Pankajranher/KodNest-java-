
// import java.util.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileHandle_demo1 {
    public static void main(String[] args) throws IOException {
        String path1 = "C:\\Users\\Panka\\Desktop\\Kodnest activities, assignments and learnings\\Java KodNest\\KodNest-Java\\track\\M09 Java 8 Essentials and File handling\\T02 file handeling\\Input.txt";
        String path2 = "C:\\Users\\Panka\\Desktop\\Kodnest activities, assignments and learnings\\Java KodNest\\KodNest-Java\\track\\M09 Java 8 Essentials and File handling\\T02 file handeling\\Output.txt";

        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);

        // try {
        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        System.out.println("Succesfull.........");
        fis.close();
        fos.close();

    }
}