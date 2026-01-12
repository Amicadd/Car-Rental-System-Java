import java.io.*;
import java.util.*;

public class FileManager {

    public static void writeToFile(String filename, String data) {
        try {
            FileWriter fw = new FileWriter(filename, true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> readFromFile(String filename) {
        List<String> list = new ArrayList<>();
        try {
            File file = new File(filename);
            if (!file.exists()) return list;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                list.add(sc.nextLine());
            }
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
