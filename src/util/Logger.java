package util;

/**
 * Minimal logger stub injected by refactor step.
 * Swap this with a real logging framework if desired.
 */
public final class Logger {
    private Logger() {}
    public static void info(Object msg) { System.out.println(msg); }
    public static void warn(Object msg) { System.out.println(msg); }
    public static void error(Object msg) { System.err.println(msg); }
}
