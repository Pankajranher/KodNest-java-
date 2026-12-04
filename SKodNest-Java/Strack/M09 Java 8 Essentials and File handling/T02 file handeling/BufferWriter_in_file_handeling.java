import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class BufferWriter_in_file_handeling {
    public static void main(String[] args) {
        String path1 = "C:\\Users\\Panka\\Desktop\\Kodnest activities, assignments and learnings\\Java KodNest\\KodNest-Java\\track\\M09 Java 8 Essentials and File handling\\T02 file handeling\\Input.txt";
        String path2 = "C:\\Users\\Panka\\Desktop\\Kodnest activities, assignments and learnings\\Java KodNest\\KodNest-Java\\track\\M09 Java 8 Essentials and File handling\\T02 file handeling\\Output.txt";
        FileReader fr = null;
        FileWriter fw = null;
        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);
            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);

            String data;

            System.out.println("BRBW Successfull...........");

            while ((data = br.readLine()) != null) {
                bw.write(data);
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            try {
                if (br != null)
                    br.close();

                if (bw != null)
                    bw.close();

                if (fr != null)
                    fr.close();

                if (fw != null)
                    fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
