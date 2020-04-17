package ch.zhaw.pm2.multichat.protocol.observerpattern;

import ch.zhaw.pm2.multichat.protocol.ConnectionHandler;

public interface Observer {
    public void updateHandler(String type, String message, String sender, String receiver);

    public void updateState(ConnectionHandler.State message);
}
