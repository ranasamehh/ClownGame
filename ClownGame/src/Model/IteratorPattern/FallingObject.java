package Model.IteratorPattern;

import Model.IteratorPattern.FallingObjectIterator;
import Model.Bomb;
import Model.Color;
import Model.Shape;
import Model.Plate;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class FallingObject {
    Iterator iterator;
    private Queue<Shape> shapes;
    //Iterator iterator=new FallingObjectIterator((FallingObject) shapes);
    int numOfBombs = 5;
    int numOfPlates = 100;
    
    Bomb bomb = new Bomb(1 / 2, (int) (2 * 0.35), "bomb.png", Color.BLACK);

    public Queue<Shape> getShapes() {
        return shapes;
    }

    public FallingObject() {
        shapes = new LinkedList<>();
//        for (int i = 0; i < numOfBombs; i++) {
//            shapes.add(bomb);
//        }
        for (int i = 0; i < numOfPlates; i++) {
            int imgNum = (int) (Math.random() * 5 + 1);
            shapes.add(new Plate(1 / 2, (int) (1 * 0.35), "plate"+imgNum+".png", Color.BLACK));
           
        }
         iterator = new FallingObjectIterator(this);
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public Iterator getIterator() {
        return this.iterator;
    }

}
