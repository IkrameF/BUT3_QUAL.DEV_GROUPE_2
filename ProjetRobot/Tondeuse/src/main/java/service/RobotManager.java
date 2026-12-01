package service;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IDeplacement;

public class RobotManager {
    private final IDeplacement strategy;

    public RobotManager(IDeplacement strategy) {
        this.strategy = strategy;
    }

    public void deplacement(EDeplacement deplacement) throws DeplacementException {
        strategy.executer(deplacement);
    }


}

