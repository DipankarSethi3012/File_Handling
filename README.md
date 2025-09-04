# Java File Handling Project

This project demonstrates basic **File Handling in Java** through different packages and classes.  
It covers creating files, writing to files, reading from files, and implementing a simple `Logger` system.

---

## 📂 Project Structure

1. **Main Class**
   - Creates a file if it does not exist.
   - Demonstrates file creation and basic file operations.

2. **FileWriting Package**
   - Demonstrates writing into a file using:
     - `FileWriter`
     - `BufferedWriter`
   - Shows how to append data instead of overwriting.

3. **FileReading Package**
   - Demonstrates reading from a file using:
     - `FileReader`
     - `BufferedReader`

4. **Logger Class**
   - Custom logger implementation.
   - Supports writing log messages to a file.
   - Reads logs from a file.
   - Deletes logs older than **5 hours** automatically using scheduled tasks.

---

## ⚡ Key Concepts

### File Creation
- Using `File` class to check existence and create a new file if missing.

```java
File file = new File("example.txt");
if (!file.exists()) {
    file.createNewFile();
}
```

### Writing to File
- `FileWriter` → Basic writing (can overwrite or append).  
- `BufferedWriter` → Efficient writing with buffering.

```java
try (BufferedWriter bw = new BufferedWriter(new FileWriter("example.txt", true))) {
    bw.write("Hello World");
    bw.newLine();
}
```

### Reading from File
- `FileReader` → Reads characters from file.  
- `BufferedReader` → Efficient reading line by line.

```java
try (BufferedReader br = new BufferedReader(new FileReader("example.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {
        System.out.println(line);
    }
}
```

### Logger
- Each log line includes a **timestamp**.
- A background cleanup task deletes logs older than 5 hours.

---

## 🔑 Try-with-Resources

In Java, when working with files, database connections, or sockets, we must **close resources** after use to avoid **resource leakage**.

Instead of manually closing in a `finally` block, Java provides **try-with-resources**:

```java
try (BufferedWriter bw = new BufferedWriter(new FileWriter("example.txt", true))) {
    bw.write("Hello with try-with-resources");
} catch (IOException e) {
    e.printStackTrace();
}
```

✅ Advantages:
- Automatically closes resources when the `try` block exits.  
- No need for explicit `finally { resource.close(); }`.  
- Prevents memory and resource leaks.

---

## 🚀 How to Run

1. Compile the project:
   ```bash
   javac Main.java
   ```

2. Run the program:
   ```bash
   java Main
   ```

---

## 📌 Summary

This project helps you understand:
- File creation and operations in Java.  
- Writing and reading files using efficient streams.  
- Handling logs with timestamps and expiry.  
- Importance of try-with-resources in preventing resource leakage.
