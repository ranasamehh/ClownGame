package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import Model.Type;
import eg.edu.alexu.csd.oop.game.GameObject;
import java.awt.image.BufferedImage;


public abstract class  Shape implements GameObject{
    
    private Color color;
    private Type type;
    private String path;
    private int x;
    private int y;
    private boolean visible;
    
    public Shape( int x, int y, String path,Color color, Type type) {
    this.color = color;
    this.type = type;
    this.x = x;
    this.y = y;
    this.path = path;
}

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }
   @Override
    public abstract int getWidth(); 

    @Override
    public abstract int getHeight(); 

    @Override
    public abstract BufferedImage[] getSpriteImages();
}
