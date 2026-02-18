package Model.ObserverPattern;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public interface Observable {
    void addObserver( Observer observer );
    void removeObserver(Observer observer);
    void notifyBombCaught(Observer observer);
}
