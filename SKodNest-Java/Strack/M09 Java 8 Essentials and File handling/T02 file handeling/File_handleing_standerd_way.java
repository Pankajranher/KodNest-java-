import java.io.FileReader;
import java.io.FileWriter;

public class File_handleing_standerd_way {
    public static void main(String[] args) {
        String path1 = "C:\\Users\\Panka\\Desktop\\Kodnest activities, assignments and learnings\\Java KodNest\\KodNest-Java\\track\\M09 Java 8 Essentials and File handling\\T02 file handeling\\Input.txt";
        String path2 = "C:\\Users\\Panka\\Desktop\\Kodnest activities, assignments and learnings\\Java KodNest\\KodNest-Java\\track\\M09 Java 8 Essentials and File handling\\T02 file handeling\\Output.txt";

        FileReader fr = null;
        FileWriter fw = null;

        System.out.println("Succesfull File reader and writer");

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;

            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        finally {
            try {
                if (fr != null)
                    fr.close();
                if (fw != null)
                    fw.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
