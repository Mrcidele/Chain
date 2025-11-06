package logsystem;

public abstract class BaseLogHandler implements LogHandler {
    protected LogHandler next;

    public BaseLogHandler setNext(LogHandler next) {
        this.next = next;
        if (next instanceof BaseLogHandler) {
            return (BaseLogHandler) next;
        }
        return this;
    }

    protected void passToNext(LogMessage log) {
        if (next != null) {
            next.processarLog(log);
        }
    }
}
