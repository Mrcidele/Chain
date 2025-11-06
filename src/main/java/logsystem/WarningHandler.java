package logsystem;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class WarningHandler extends BaseLogHandler {
    private static final String LEVEL = "WARNING";
    private final File outFile;
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public WarningHandler() {
        this("logs/warnings.txt");
    }

    public WarningHandler(String path) {
        this.outFile = new File(path);
        File parent = outFile.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
    }

    @Override
    public void processarLog(LogMessage log) {
        if (LEVEL.equalsIgnoreCase(log.getNivel())) {
            String line = "[" + log.getTimestamp().format(fmt) + "] WARNING: " + log.getMensagem();
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(outFile, true))) {
                bw.write(line);
                bw.newLine();
                System.out.println("[WARNING] gravado em arquivo: " + outFile.getPath());
            } catch (IOException e) {
                System.err.println("Falha ao escrever warning em arquivo: " + e.getMessage());
            }
        } else {
            passToNext(log);
        }
    }
}
