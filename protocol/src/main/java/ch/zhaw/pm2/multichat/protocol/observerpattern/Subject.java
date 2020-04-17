package ch.zhaw.pm2.multichat.protocol.observerpattern;

public interface Subject {
    public void registerObserver(Observer observer);

    public void removeObserver(Observer observer);

    public void notifyObservers();
}
