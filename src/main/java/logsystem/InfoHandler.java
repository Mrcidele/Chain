package logsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InfoHandler extends BaseLogHandler {
    private static final String LEVEL = "INFO";
    private final List<LogMessage> stored = new ArrayList<>();

    @Override
    public void processarLog(LogMessage log) {
        if (LEVEL.equalsIgnoreCase(log.getNivel())) {
            stored.add(log);
            System.out.println("[INFO] armazenado em memória: " + log.getMensagem());
        } else {
            passToNext(log);
        }
    }

    public List<LogMessage> getStoredLogs() {
        return Collections.unmodifiableList(stored);
    }
}
