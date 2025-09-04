package FileReading;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        File file = new File("D:\\JavaProjects\\FileHandling\\src\\FileReading\\reading.txt");
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(file));
            //This is how we read character by character
//            int i;
//            while((i = br.read()) != -1) {
//                System.out.print((char) i);
//            }

            //This is how we read line by line
            String line;

            while((line = br.readLine()) != null) {
                System.out.println("line: " + line);
            }
        } catch (Exception e){
            System.out.println("Unable to read the data from the file: ");
        } finally {
            br.close();
        }
    }
}
