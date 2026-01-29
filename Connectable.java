package edu.rpi.csci2600.gildem4;

import java.io.IOException;

public interface Connectable {
    void connect() throws IOException;
    void send(String message);
    String receive();
    int getPort();
}
