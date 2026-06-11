import java.io.*;

public class FileExample {
    public static void main(String[] args) {
        File out = new File("output.txt");
        try (PrintWriter pw = new PrintWriter(new FileWriter(out))) {
            pw.println("Hello from FileExample");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedReader br = new BufferedReader(new FileReader(out))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
