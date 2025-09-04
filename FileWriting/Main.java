package FileWriting;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        File file = new File("D:\\JavaProjects\\FileHandling\\src\\FileWriting\\writing.txt");

        if(!file.exists()) {
            file.createNewFile();
            System.out.println("Created file: " + file.getAbsolutePath());
        }
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(file, true));
            bw.newLine();
            bw.write("Hello writing into the file");
            bw.newLine();
            bw.flush();//when we want to write data immediately.(Otherwise trhe data is written before closing the file)
            bw.write("The second line is here");
            bw.newLine();
            bw.write("Happy Happy oyee");
        } catch (Exception e) {
            System.out.println("Unable to write to the file: " + e.getMessage());
        } finally {
             bw.close(); //always close the resources open, Otherwise we are wasting the resources.
        }
    }
}

//Note: If we don't use true in the fileWriter Constructor That data starts written from the first line of the file and the content is being overridden
//So to avoid the above issue we use true in the fileWriter constructor
//By writing true we ensure that the that starts writing from the end of the line where the old content ends.