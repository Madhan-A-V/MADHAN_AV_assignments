import java.io.*;

public class FileRead {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("nonexistent.txt");
            BufferedReader br = new BufferedReader(fr);
            System.out.println(br.readLine());
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found! Please check the path.");
        } catch (IOException e) {
            System.out.println("Error while reading the file.");
        }
    }
}
