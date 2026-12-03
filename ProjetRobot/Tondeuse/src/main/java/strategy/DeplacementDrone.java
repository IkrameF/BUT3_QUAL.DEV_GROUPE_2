package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;
import interfaces.IDeplacement;

public class DeplacementDrone implements IDeplacement {
    private final IRobot drone;

    public DeplacementDrone(IRobot drone) {
        this.drone = drone;
    }

    // Déplacer horizontalement
    @Override
    public void executer(EDeplacement deplacement) throws DeplacementException {

    }

    public void deplacer_diagonalement() {

    }

    public void deplacer_coordonnees() {

    }

    public void gererAltitude() {

    }

    public void monter() {

    }

    public void descendre() {

    }

    public void decoler(){

    }

    public void atterrir(){

    }

    public void aller_point_depart(){}

    public void tourner(){

    }

    public void vol_stationnaire(){

    }




}
