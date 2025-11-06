package logsystem;

import java.time.format.DateTimeFormatter;

public class DebugHandler extends BaseLogHandler {
    private static final String LEVEL = "DEBUG";
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void processarLog(LogMessage log) {
        if (LEVEL.equalsIgnoreCase(log.getNivel())) {
            System.out.println("[DEBUG] " + log.getTimestamp().format(fmt) + " - " + log.getMensagem());
        } else {
            passToNext(log);
        }
    }
}
