package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IDeplacement;
import modele.Drone;
import modele.Case3D;
import java.util.logging.Logger;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static enumerations.EDirection.WEST;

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

        if(actuelle.getZ() == 0){
            throw new DeplacementException("Si vous souhaitez decoller, utilisez la méthode decoller() s'il vous plaît");
        }

        Case3D suivante=new Case3D(actuelle.getX(), actuelle.getY(), actuelle.getZ()+1);

        if(!drone.getGrille().estDansGrille(suivante)){
            throw new DeplacementException("montée impossible: la position z = "+suivante.getZ()+ " est hors de la grille");
        }

        drone.setCaseActuelle(suivante);
    }

    public void descendre() throws DeplacementException {
        Case3D actuelle = drone.getCaseActuelle();
        if(actuelle==null){
            throw new DeplacementException("La position actuelle du drone est indéfinie");
        }

        if(actuelle.getZ() == 0){
            throw new DeplacementException("Vous ne pouvez pas descendre plus (z=0)");
        }

        if(actuelle.getZ() == 1){
            throw new DeplacementException("Si vous souhaitez atterir, utilisez la méthode atterrir() s'il vous plaît");
        }

        Case3D suivante = new Case3D(actuelle.getX(), actuelle.getY(), actuelle.getZ()-1);

        drone.setCaseActuelle(suivante);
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

    public void tourner(EDeplacement sens)throws DeplacementException {
       if (sens == null) {
           throw new DeplacementException("La rotation ne peut pas être nulle");
       }


       switch (sens) {
           case D:
               deplacerADroite();
               break;
           case G:
               deplacerAGauche();
               break;
           default:
               throw new DeplacementException("Rotation invalide: "+ sens);
       }


}



    public void volStationnaire(){
        LOGGER.info("Vol stationnaire");
    }


    private void deplacerADroite() {
        switch (drone.getSens()) {
            case NORTH:
                drone.setSens(EAST);
                break;
            case EAST:
                drone.setSens(SOUTH);
                break;
            case WEST:
                drone.setSens(NORTH);
                break;
            case SOUTH:
                drone.setSens(WEST);
                break;
            default:
                break;
        }
    }

    private void deplacerAGauche() {
        switch (drone.getSens()) {
            case NORTH:
                drone.setSens(WEST);
                break;
            case EAST:
                drone.setSens(NORTH);
                break;
            case WEST:
                drone.setSens(SOUTH);
                break;
            case SOUTH:
                drone.setSens(EAST);
                break;
            default:
                break;
        }
    }

}
