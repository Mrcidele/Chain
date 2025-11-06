package logsystem;

public class ErrorHandler extends BaseLogHandler {
    private static final String LEVEL = "ERROR";

    @Override
    public void processarLog(LogMessage log) {
        if (LEVEL.equalsIgnoreCase(log.getNivel())) {
            System.out.println("[ERROR] NOTIFICAÇÃO POR E-MAIL: " + log.getMensagem());
        } else {
            passToNext(log);
        }
    }
}
