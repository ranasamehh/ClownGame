package Model.IteratorPattern;

import Model.Shape;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class FallingObjectIterator implements Iterator{
    
    private FallingObject fallingObject;
    private int index;

    public FallingObjectIterator(FallingObject fallingObject) {
        this.fallingObject = fallingObject;
        this.index = 0;
        
        if (this.fallingObject == null) 
            throw new IllegalArgumentException("FallingObject cannot be null");
    }

    @Override
    public boolean hasNext() {
        if(index < fallingObject.getShapes().size())
         return true;
        return false;
                 
    }

    @Override
    public Shape next() {
       if (this.hasNext()) {
            return fallingObject.getShapes().toArray(new Shape[0])[index++];
        } return null;
    }
}