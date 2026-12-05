package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IDeplacement;
import modele.Drone;
import modele.Case3D;
import java.util.logging.Logger;

public class DeplacementDrone implements IDeplacement {
    private final Drone drone;
    private static final Logger LOGGER = Logger.getLogger(DeplacementDrone.class.getName());

    public DeplacementDrone(Drone drone) {
        this.drone = drone;
    }

    // Déplacer horizontalement
    @Override
    public void executer(EDeplacement deplacement) throws DeplacementException {

    }

    public void deplacerDiagonalement() {

    }

    public void deplacerCoordonnees() {

    }

    public void gererAltitude() {

    }

    public void monter() throws DeplacementException {
        Case3D actuelle=drone.getCaseActuelle();
        if(actuelle==null){
            throw new DeplacementException("La position actuelle du drone est indéfinie");
        }

        Case3D suivante=new Case3D(actuelle.getX(), actuelle.getY(), actuelle.getZ()+1);

        if(!drone.getGrille().estDansGrille(suivante)){
            throw new DeplacementException("montée impossible: la position z = "+suivante.getZ()+ " est hors de la grille");
        }

        drone.setCaseActuelle(suivante);
    }

    public void descendre() {

    }

    public void decoler(){
        if(drone.getCaseActuelle().getZ()!=0){
            throw new IllegalArgumentException("Le drone est deja dans les airs");
        }

        Case3D nvCase=new Case3D(drone.getCaseActuelle().getX(), drone.getCaseActuelle().getY(),1);
        drone.setCaseActuelle(nvCase);
    }

    public void atterrir(){
        if(drone.getCaseActuelle().getZ() == 0){
            throw new IllegalArgumentException("Le drone a déjà atterri");
        }

        Case3D nvCase = new Case3D(drone.getCaseActuelle().getX(), drone.getCaseActuelle().getY(), 0);
        drone.setCaseActuelle(nvCase);
    }

    public void allerPointDepart(){}

    public void tourner(){

    }

    public void volStationnaire(){
        LOGGER.info("Vol stationnaire");
    }




}
