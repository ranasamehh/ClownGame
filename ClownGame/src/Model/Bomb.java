package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import Model.Color;
import Model.Shape;
import Model.Type;
import java.awt.image.BufferedImage;

public class Bomb extends Shape {

    private int width;
    private int height;

    private static final int MAX_MSTATE = 1;
    private BufferedImage[] spriteImages = new BufferedImage[MAX_MSTATE];

    public Bomb(int x, int y, String path, Color color) {
       
        super(x, y, path, color, Type.BOMB);
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    public void setImage(BufferedImage[] images) {
        this.spriteImages = images;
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
