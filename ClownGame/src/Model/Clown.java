package Model;



import Model.Shape;
import Model.Type;
import eg.edu.alexu.csd.oop.game.GameObject;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Stack;
import javax.imageio.ImageIO;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Clown implements GameObject{

    
    private Stack<Shape> stackR, stackL;
    private int x, y;//, rightX, rightY, leftX, leftY;
    private Rectangle leftHandArea;
    private Rectangle rightHandArea;
    private final int distToHand=0, HANDWIDTH=75, HANDHEIGHT=90; 
    boolean visible;
    private String path ;
     private BufferedImage clownImage;
   // private Observer observer;
    private int score;
    public Clown(int x, int y,String path ) {
        this.stackR = new Stack<>();
        this.stackL = new Stack<>();
        //this.HANDWIDTH = HANDWIDTH;
       // this.HANDHEIGHT = HANDHEIGHT;
        this.x = x;
        this.y = y;
        //this.distToHand = distToHand;
        this.leftHandArea = new Rectangle(x - distToHand, y, HANDWIDTH, HANDHEIGHT);
        this.rightHandArea = new Rectangle(x + distToHand, y, HANDWIDTH, HANDHEIGHT);
        this.visible = true;
        this.path=path;
        
        try {
            this.clownImage = ImageIO.read(getClass().getClassLoader().getResourceAsStream(path));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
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
//        this.y = y;
    }

    /*public int getRightX() {
        return rightX;
    }

    public void setRightX(int rightX) {
        this.rightX = rightX;
    }

    public int getRightY() {
        return rightY;
    }

    public void setRightY(int rightY) {
        this.rightY = rightY;
    }

    public int getLeftX() {
        return leftX;
    }

    public void setLeftX(int leftX) {
        this.leftX = leftX;
    }

    public int getLeftY() {
        return leftY;
    }

    public void setLeftY(int leftY) {
        this.leftY = leftY;
    }
*/
    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    void catchShape(Shape shape) {
        if (intersectLeftHand(shape)) {
            stackL.push(shape);
            checkLastThreeColors(stackL);
            shape.setX(x - distToHand);
             shape.setY(y);
        } else if (intersectRightHand(shape)) {
            stackR.push(shape);
            checkLastThreeColors(stackR);
            shape.setX(x + distToHand);
            shape.setY(y);
        }

        if (shape.equals(Type.BOMB)) {
            score = 0; // lose score
           // notifyObserver();
        }
    }

    private void checkLastThreeColors(Stack<Shape> stack) {
        if (stack.size() >= 3) {
            Shape s1 = stack.pop();
            Shape s2 = stack.pop();
            Shape s3 = stack.pop();
            if (s1.getColor().equals(s2.getColor()) && s2.getColor().equals(s3.getColor())) {
                score += 5; // gain score
            } else {
                stack.push(s3);
                stack.push(s2);
                stack.push(s1);
            }
        }
    }
   
   /* private boolean intersectLeft(Clown clown, Shape shape) {
        return (Math.abs((clown.getLeftX() + clown.HANDWIDTH / 2) - (shape.getX() + shape.getWidth() / 2)) <= clown.HANDWIDTH) && (Math.abs((clown.getLeftY() + clown.HANDHEIGHT / 2) - (shape.getY() + shape.getHeight() / 2)) <= clown.HANDHEIGHT);
    }

    private boolean intersectRight(Clown clown, Shape shape) {
        return (Math.abs((clown.getRightX() + clown.HANDWIDTH / 2) - (shape.getX() + shape.getWidth() / 2)) <= clown.HANDWIDTH) && (Math.abs((clown.getRightY() + clown.HANDHEIGHT / 2) - (shape.getY() + shape.getHeight() / 2)) <= clown.HANDHEIGHT);
    }
*/
    boolean intersectLeftHand(Shape shape) {
        return leftHandArea.intersects(shape.getX(), shape.getY(), shape.getWidth(), shape.getHeight());
            
    }
    
    boolean intersectRightHand(Shape shape){
        return rightHandArea.intersects(shape.getX(), shape.getY(), shape.getWidth(), shape.getHeight());
    }
    
   public void move(int newX) {
        this.x = newX;
        this.leftHandArea.setLocation(newX - distToHand, y);
        this.rightHandArea.setLocation(newX + distToHand, y);
    }

   /*private void notifyObserver() {
        if (observer != null) 
            observer.notifybomb();
        
    }
*/
    
    @Override
    public boolean isVisible() {
        return this.visible;
    }

    @Override
    public int getWidth() {
 return clownImage.getWidth();   
    }

    @Override
    public int getHeight() {
return clownImage.getHeight();
    }

    @Override
    public BufferedImage[] getSpriteImages() {
  return new BufferedImage[]{clownImage};
    }

}
