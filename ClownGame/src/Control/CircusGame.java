/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Model.FactoryPattern.BombFactory;
import Model.Clown;
import Model.StrategyPattern.DifficultyStrategy;
import Model.StrategyPattern.Easy;
import Model.IteratorPattern.FallingObject;
import Model.StrategyPattern.Hard;
import Model.ImageObject;
import Model.StrategyPattern.Medium;
import Model.ObserverPattern.Observer;
import Model.FactoryPattern.PlateFactory;
import Model.FactoryPattern.ShapeFactory;
import Model.Type;
import eg.edu.alexu.csd.oop.game.GameObject;
import eg.edu.alexu.csd.oop.game.World;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

public class CircusGame implements World,Observer {

    private static int MAX_TIME = 10 * 60 * 1000; // 1 minute
    private static int DEFAULT_SEPEED = 10;
    private static int DEFAULT_CONTROL_SEPEED = 20;
    private static int shapesNum;
    private long startTime;
    private int score;
    final int width;
    final int height;
    Clown clown1;
    Clown clown2;
    private DifficultyStrategy strategy;
    private final List<GameObject> constant = new LinkedList<GameObject>();
    private final List<GameObject> moving = new LinkedList<GameObject>();
    private final List<GameObject> control = new LinkedList<GameObject>();
    FallingObject shapes;
    private ShapeFactory plateFactory;
    private ShapeFactory bombFactory;

    public CircusGame(int screenWidth, int screenHeight) {
        width = screenWidth;
        height = screenHeight;
        clown1 = new Clown(width / 2, (int) (height * 0.5), "clown.png");
        clown2 = new Clown(width / 8, (int) (height * 0.5), "clown.png");
        control.add(clown1);
        control.add(clown2);
        startTime = System.currentTimeMillis();
        strategy = new Easy();
        int barHeight = 100;
        int leftBarX = 250;
        int rightBarX = width - 250;
        shapesNum = new Easy().getNumberOfBombs();
        shapes = new FallingObject(); 
        plateFactory = new PlateFactory();
        bombFactory = new BombFactory();
        if (shapes.getShapes().isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        for (int i = 0; i < shapesNum; i++) {
            int x;
            int y = barHeight;
            int imgNum = (int) (Math.random() * 5 + 1); 
            String imagePath = "plate" + imgNum + ".png";
            String bombImagePath = "bomb.png";
            if (i % 2 == 0) {
                x = rightBarX;
            } else {
                x = leftBarX;
            }
            if (i % 2 == 0) {
                moving.add(plateFactory.createShape());
            } else {
                moving.add(bombFactory.createShape());
            }

        }
    }

    private boolean gameEnded = false;
    int n = 0;

    @Override
    public boolean refresh() {

        if (gameEnded) {
            return false;
        }

        boolean timeout = System.currentTimeMillis() - startTime > MAX_TIME;

        if (score >= 30) {
            strategy = new Medium();
        } else if (score >= 100) {
            strategy = new Hard();
        }
        shapesNum = strategy.getNumberOfBombs();

        for (GameObject o : moving.toArray(new GameObject[moving.size()])) {
            if (o instanceof ImageObject) {
                ImageObject imageObject = (ImageObject) o;
                imageObject.setY(imageObject.getY() + 1);

                if (imageObject.getY() == getHeight()) {
                    imageObject.setY(-1 * (int) (Math.random() * getHeight()));
                    imageObject.setX((int) (Math.random() * getWidth()));
                }

                imageObject.setX(imageObject.getX() + (Math.random() > 0.5 ? 2 : -2));

                for (GameObject otherObject : moving) {
                    if (otherObject != imageObject && intersect(imageObject, otherObject)) {
                        imageObject.setY(-1 * (int) (Math.random() * height));
                        imageObject.setX((int) (Math.random() * width));
                    }
                }
                for (GameObject clown : control) {
                    if (o != clown && clown instanceof Clown) {
                        Clown c = (Clown) clown;
                        if (c.isVisible() && intersect(imageObject, (GameObject) c)) {
                            if (imageObject.getType() == Type.BOMB) {
                                moving.remove(imageObject);
                                update();
                                gameEnded=true;
                                  
                               return false;
                            } else if (imageObject.getType() == Type.PLATE) {
                                n += 1;
                                moving.remove(imageObject);
                            }
                            if (n % 3 == 0) {
                                score += 10;
                            }
                        }
                    }
                }

            }
        }

        if (clown1.getX() < 0) {
            clown1.setX(0);
        }

        if (clown1.getX() + clown1.getWidth() > width / 2) {
            clown1.setX(width / 2 - clown1.getWidth());
        }

        if (clown2.getX() < width / 2) {
            clown2.setX(width / 2);
        }

        if (clown2.getX() + clown2.getWidth() > width) {
            clown2.setX(width - clown2.getWidth());
        }

        if (gameEnded) {
            return false;
        }

        return !timeout;
    }

    @Override
    public List<GameObject> getConstantObjects() {
        return this.constant;
    }

    @Override
    public List<GameObject> getMovableObjects() {
        return this.moving;
    }

    @Override
    public List<GameObject> getControlableObjects() {
        return this.control;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    private boolean intersect(GameObject o1, GameObject o2) {
        return (Math.abs((o1.getX() + o1.getWidth() / 2) - (o2.getX() + o2.getWidth() / 2)) <= o1.getWidth())
                && (Math.abs((o1.getY() + o1.getHeight() / 2) - (o2.getY() + o2.getHeight() / 2)) <= o1.getHeight());
    }
    @Override
    public String getStatus() {
        return "Score=" + score + "   |   Time=" + Math.max(0, (MAX_TIME - (System.currentTimeMillis() - startTime)) / 1000);
    }

    @Override
    public int getSpeed() {
        return DEFAULT_SEPEED;
    }

    @Override
    public int getControlSpeed() {
        return DEFAULT_CONTROL_SEPEED;
    }

    @Override
    public void update() {
    score=0;
    MAX_TIME=0;
    getStatus();
    }

}
