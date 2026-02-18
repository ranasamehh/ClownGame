/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.FactoryPattern;

import Model.ImageObject;
import Model.Type;
import eg.edu.alexu.csd.oop.game.GameObject;

public class BombFactory implements ShapeFactory {

    @Override
    public GameObject createShape() {
        
        String imagePath = "bomb.png";
        return new ImageObject(0, 0,Type.BOMB, imagePath);
    }
    
}
