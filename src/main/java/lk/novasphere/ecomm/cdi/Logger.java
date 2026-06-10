package lk.novasphere.ecomm.cdi;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import lk.novasphere.ecomm.annotation.Console;

@ApplicationScoped
public class Logger {
    public void log(@Observes String message) {
        System.out.println("Logger : " + message);
    }

    public void consoleLog(@Observes @Console String message) {
        System.out.println("Console : " + message);
    }
}
