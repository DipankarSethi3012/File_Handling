package LoggerClass;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String file =  "D:\\JavaProjects\\FileHandling\\src\\LoggerClass\\log.txt";
        Logger logger = new Logger(file);

        logger.log("Adding my first log");

        logger.log("Adding my second log");

        logger.getLogs();

    }
}
