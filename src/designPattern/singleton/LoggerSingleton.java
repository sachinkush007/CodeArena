package designPattern.singleton;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoggerSingleton {

    private static volatile LoggerSingleton instance = null;

    private LoggerSingleton() {
    }


    public static LoggerSingleton getInstance() {
        if (instance == null) {
            synchronized (LoggerSingleton.class) {
                if (instance == null) {
                    instance = new LoggerSingleton();
                }
            }

        }
        return instance;
    }

    public void log(String message) {
        System.out.println(message);
    }

    static void main() {

//        ExecutorService executor= Executors.newSingleThreadExecutor();
        LoggerSingleton logger1 = LoggerSingleton.getInstance();
        LoggerSingleton logger2 = LoggerSingleton.getInstance();

        System.out.println(logger1 == logger2);

        logger1.log("Application started");
        logger2.log("Payment completed");

    }
}
