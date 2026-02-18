package Model.StrategyPattern;

import Model.StrategyPattern.DifficultyStrategy;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class Hard implements DifficultyStrategy {

    @Override
    public int getNumberOfBombs() {
        return 30;
    }
}
