package strategy;

import enumerations.EDeplacement;
import enumerations.EDiagonale;
import exceptions.DeplacementException;
import interfaces.IDeplacement;
import modele.Drone;
import modele.Case3D;

import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static enumerations.EDirection.WEST;

public class DeplacementDrone implements IDeplacement {
    private final Drone drone;

    public DeplacementDrone(Drone drone) {
        this.drone = drone;
    }

    // Déplacer horizontalement
    @Override
    public void executer(EDeplacement deplacement) throws DeplacementException {
        switch (deplacement) {
            case A:
                deplacerEnAvant();
                break;
            case D:
                deplacerADroite();
                break;
            case G:
                deplacerAGauche();
                break;
            default:
                break;
        }
    }

    public void deplacerDiagonalement(EDiagonale diagonale)throws DeplacementException {

    }

    public void deplacerCoordonnees() {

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

    public void allerPointDepart(){}

    public void tourner(){

    }

    public void volStationnaire(){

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

    private void deplacerEnAvant() throws DeplacementException {
        int x = drone.getCaseFinale().getX();
        int y = drone.getCaseFinale().getY();
        switch (drone.getSens()) {
            case NORTH:
                y--;
                break;
            case EAST:
                x++;
                break;
            case WEST:
                x--;
                break;
            case SOUTH:
                y++;
                break;
            default:
                break;
        }

        try {
            drone.setCaseFinale(drone.getGrille().getCase(x, y));
        } catch (IndexOutOfBoundsException e) {
            throw new DeplacementException("Déplacement Impossible !");
        }
    }




}
