import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogHistory {

    public void addLog(String files, String logContent) {
        String filePath = "";
        if (files == "login")
            filePath = "sysHistory\\loginLog.log";
        else
            filePath = "sysHistory\\errorLog.log";

        try {
            String currentTime = "";
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss.SSS");
            LocalDateTime localtime = LocalDateTime.now();

            currentTime = timeFormat.format(localtime);

            String logStatement = "[" + currentTime + "] | " + logContent + "\n";
            Files.write(Paths.get(filePath), logStatement.getBytes(), StandardOpenOption.APPEND);

        } catch (IOException e) {
            System.out.print(e);
        } catch (Exception e) {
            System.out.print(e);
        }
    }
}
