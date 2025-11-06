package logsystem;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DebugHandler debug = new DebugHandler();
        InfoHandler info = new InfoHandler();
        WarningHandler warning = new WarningHandler();
        ErrorHandler error = new ErrorHandler();

        debug.setNext(info).setNext(warning).setNext(error);

        LogMessage m1 = new LogMessage("DEBUG", "Detalhe de debug", LocalDateTime.now());
        LogMessage m2 = new LogMessage("INFO", "Informação importante", LocalDateTime.now());
        LogMessage m3 = new LogMessage("WARNING", "Quase um problema", LocalDateTime.now());
        LogMessage m4 = new LogMessage("ERROR", "Algo deu errado!", LocalDateTime.now());

        System.out.println("--- Enviando mensagens de teste ---");
        debug.processarLog(m1);
        debug.processarLog(m2);
        debug.processarLog(m3);
        debug.processarLog(m4);

        System.out.println("\n--- Logs armazenados em InfoHandler ---");
        List<LogMessage> stored = info.getStoredLogs();
        if (stored.isEmpty()) {
            System.out.println("Nenhum log INFO armazenado.");
        } else {
            for (LogMessage lm : stored) {
                System.out.println(lm);
            }
        }

        System.out.println("\nVerifique o arquivo 'logs/warnings.txt' para mensagens WARNING.");
    }
}
