package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IDeplacement;
import modele.Drone;
import modele.Case3D;

public class DeplacementDrone implements IDeplacement {
    private final Drone drone;

    public DeplacementDrone(Drone drone) {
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
        if(drone.getCaseActuelle().getZ() == 0){
            throw new IllegalArgumentException("Le drone a déjà atterri");
        }

        Case3D nvCase = new Case3D(drone.getCaseActuelle().getX(), drone.getCaseActuelle().getY(), 0);
        drone.setCaseActuelle(nvCase);
    }

    public void aller_point_depart(){}

    public void tourner(){

    }

    public void vol_stationnaire(){

    }




}
