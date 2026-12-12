package Utilities;

import abstractions.ILogger;

public class ConsoleLogger implements ILogger {

    @Override
    public void Log(String message) {
        IO.println(message);
    }
}
