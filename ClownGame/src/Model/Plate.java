package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



import Model.Type;
import java.awt.image.BufferedImage;


public class Plate extends Shape { 
    private int width;
    private int height;
    private int x;
    private int y;
    private static final int MAX_MSTATE = 1;
    private BufferedImage[] spriteImages = new BufferedImage[MAX_MSTATE];
    
    
    
    
    public Plate(int x, int y, String path, Model.Color color) {
      super(x,y,path,color,Type.PLATE);
    }
   
    
 public void setImage(BufferedImage[] images) {
        this.spriteImages = images;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

    @Override
    public BufferedImage[] getSpriteImages() {
                return spriteImages;

    }

    @Override
    public boolean isVisible() {
        return true;
    }
    
    
}
