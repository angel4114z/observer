package ejercicioobserver.subject;

import ejercicioobserver.observer.Observer;

public interface Subject {
    
    public void registerObserver(Observer observer);
    public void removeOberserver(Observer observer);
    public void notifyObserver();
}
