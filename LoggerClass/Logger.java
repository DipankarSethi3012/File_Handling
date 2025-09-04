package LoggerClass;

import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.*;

public class Logger {
    private final String path;
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private final long EXPIRY_HOURS = 5;

    public Logger(String path) throws IOException {
        File file = new File(path);
        this.path = path;

        if (!file.exists()) {
            file.createNewFile();
        }

        // Schedule cleanup every hour
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(this::deleteOldLogs, 1, 1, TimeUnit.HOURS);
    }

    // Add timestamp to each log
    public void log(String message) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) {
            String timestamp = LocalDateTime.now().format(formatter);
            bw.write(timestamp + " | " + message);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Unable to log the data to file: " + path);
        }
    }

    // Read all logs
    public void getLogs() {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Unable to read the logs from the file: " + path);
        }
    }

    // Delete logs older than 5 hours
    private void deleteOldLogs() {
        File tempFile = new File(path + ".tmp");
        LocalDateTime now = LocalDateTime.now();

        try (BufferedReader br = new BufferedReader(new FileReader(path));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|", 2);
                if (parts.length < 2) continue;

                LocalDateTime logTime = LocalDateTime.parse(parts[0].trim(), formatter);
                Duration age = Duration.between(logTime, now);

                if (age.toHours() < EXPIRY_HOURS) {
                    bw.write(line);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error while cleaning old logs: " + e.getMessage());
        }

        // Replace original file with cleaned file
        File originalFile = new File(path);
        if (originalFile.delete()) {
            tempFile.renameTo(originalFile);
        }
    }
}
