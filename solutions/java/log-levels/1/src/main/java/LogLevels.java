public class LogLevels {
    
    public static String message(String logLine) {
        int posicao = logLine.indexOf(':');
        return logLine.substring(posicao + 1).trim();
    }

    public static String logLevel(String logLine) {
        int pos1 = logLine.indexOf('[');
        int pos2 = logLine.indexOf(']');

        return logLine.substring(pos1 + 1, pos2).trim().toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine)+" ("+logLevel(logLine)+")";
    }
}
