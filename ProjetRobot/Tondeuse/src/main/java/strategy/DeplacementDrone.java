package strategy;

import enumerations.EDeplacement;
import enumerations.EDiagonale;
import enumerations.EDirection;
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
        if (diagonale == null) {
            throw new DeplacementException("Le déplacement diagonal ne peut pas être nul");
        }

        for (int i = 0; i < diagonale.getNombreCases(); i++) {
            int x = 0;
            int y = 0;

            switch (drone.getSens()) {
                case NORTH:
                    y = -1;
                    x = (diagonale == EDiagonale.AVANT_GAUCHE) ? -1 : 1;
                    break;
                case EAST:
                    x = 1;
                    y = (diagonale == EDiagonale.AVANT_GAUCHE) ? -1 : 1;
                    break;
                case SOUTH:
                    y = 1;
                    x = (diagonale == EDiagonale.AVANT_GAUCHE) ? 1 : -1;
                    break;
                case WEST:
                    x = -1;
                    y = (diagonale == EDiagonale.AVANT_GAUCHE) ? 1 : -1;
                    break;
                default:
                    throw new DeplacementException("Direction invalide: " + drone.getSens());
            }

            Case3D actuelle = drone.getCaseActuelle();
            Case3D suivante = new Case3D(
                    actuelle.getX() + x,
                    actuelle.getY() + y,
                    actuelle.getZ());

            if (!drone.getGrille().estDansGrille(suivante)) {
                throw new DeplacementException(
                        "Déplacement diagonal impossible vers (" + suivante.getX() + ", " + suivante.getY() + ", " + suivante.getZ() + ")");
            }

            drone.setCaseActuelle(suivante);
        }
    }


    public void deplacerCoordonnees(int x, int y, int z) throws DeplacementException {
        //gerer les deplacements Z en appelant monter descendre, decoller atterir

        //verifier si le robot est dans la grille et si il est possible d'aller a la position voulue
        Case3D cible=new Case3D(x, y, z);

        if(!drone.getGrille().estDansGrille(cible)){
            throw new DeplacementException(
                    "coordonnées hors périmètre: ("+ x+", " +y+", "+z+")");
        }

        int altitudeActuelle = drone.getCaseActuelle().getZ();
        if (z > altitudeActuelle){
            if (altitudeActuelle==0){
                decoller();
            }

            while (drone.getCaseActuelle().getZ()<z){
                monter();
            }
        }else if(z<altitudeActuelle){
            if(z==0){
                while(drone.getCaseActuelle().getZ()>1){
                    descendre();
                }
                atterrir();
            }else{
                while(drone.getCaseActuelle().getZ()>z){
                    descendre();
                }
            }
        }

        while(drone.getCaseActuelle().getX()!=x){
            EDirection direction=(x>drone.getCaseActuelle().getX()) ? EAST : WEST;
            //deplacer dans la direction voulue
            EDeplacement deplacement = obtenirRotationVers(direction);
            if (deplacement != null){
                tourner(deplacement);
            }

            Case3D actuelle=drone.getCaseActuelle();
            int Xvoulu=(x>actuelle.getX()) ? 1: -1;
            Case3D suivante= new Case3D(actuelle.getX()+Xvoulu, actuelle.getY(), actuelle.getZ());

            if(!drone.getGrille().estDansGrille(suivante)){
                throw new DeplacementException("Deplacement impossible sur X vers "+ x);
            }

            drone.setCaseActuelle(suivante);
        }

        while(drone.getCaseActuelle().getY()!=y){
            EDirection direction=(y>drone.getCaseActuelle().getY()) ? SOUTH : NORTH;
            //deplacer dans la direction voulue
            EDeplacement deplacement = obtenirRotationVers(direction);
            if (deplacement != null) {
                tourner(deplacement);
            }

            Case3D actuelle=drone.getCaseActuelle();
            int Yvoulu=(y>actuelle.getY()) ? 1: -1;
            Case3D suivante= new Case3D(actuelle.getX(), actuelle.getY()+Yvoulu, actuelle.getZ());

            if(!drone.getGrille().estDansGrille(suivante)){
                throw new DeplacementException("Deplacement impossible sur Y vers "+ y);
            }

            drone.setCaseActuelle(suivante);
        }
    }



    public void monter() throws DeplacementException {
        Case3D actuelle=drone.getCaseActuelle();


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


        if(actuelle.getZ() == 0){
            throw new DeplacementException("Vous ne pouvez pas descendre plus (z=0)");
        }

        if(actuelle.getZ() == 1){
            throw new DeplacementException("Si vous souhaitez atterir, utilisez la méthode atterrir() s'il vous plaît");
        }

        Case3D suivante = new Case3D(actuelle.getX(), actuelle.getY(), actuelle.getZ()-1);

        drone.setCaseActuelle(suivante);
    }

    public void decoller() throws DeplacementException {
        if(drone.getCaseActuelle().getZ()!=0){
            throw new DeplacementException("Le drone est deja dans les airs");
        }

        Case3D nvCase=new Case3D(drone.getCaseActuelle().getX(), drone.getCaseActuelle().getY(),1);
        drone.setCaseActuelle(nvCase);
    }

    public void atterrir() throws DeplacementException{
        if(drone.getCaseActuelle().getZ() == 0){
            throw new DeplacementException("Le drone a déjà atterri");
        }

        Case3D nvCase = new Case3D(drone.getCaseActuelle().getX(), drone.getCaseActuelle().getY(), 0);
        drone.setCaseActuelle(nvCase);
    }

    // Overloading pour atterir à la position initiale
    public void atterrir(boolean atterrirInitiale) throws DeplacementException {
        if (atterrirInitiale) {
            Case3D caseCible = drone.getCaseInitiale();
            this.deplacerCoordonnees(caseCible.getX(), caseCible.getY(), caseCible.getZ());
        }else {
            atterrir();
        }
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

        Case3D suivante = new Case3D(x, y, drone.getCaseFinale().getZ());
        if (!drone.getGrille().estDansGrille(suivante)) {
            throw new DeplacementException("Déplacement Impossible !");
        }
        drone.setCaseFinale(suivante);
    }




    public void tourner(EDeplacement sens)throws DeplacementException {

        switch (sens) {
            case D:
                deplacerADroite();
                break;
            case G:
                deplacerAGauche();
                break;
            default:
                throw new DeplacementException("Rotation invalide: " + sens + " (mettre D pour la droite et G pour la gauche)");
        }
    }


    //methode pour obtenir la rotation (droite ou gauche) selon la direction
    private EDeplacement obtenirRotationVers(EDirection direction) throws DeplacementException {
         if (direction == null) {
             throw new DeplacementException("La direction ne peut pas être nulle");
         }

         EDirection sensActuel = drone.getSens();
         if (sensActuel == direction) {
             return null;
         }


         if ((sensActuel == NORTH && direction == EAST)
                 || (sensActuel == EAST && direction == SOUTH)
                 || (sensActuel == SOUTH && direction == WEST)
                 || (sensActuel == WEST && direction == NORTH)) {
             return EDeplacement.D;
         }

         return EDeplacement.G;
     }


    public void volStationnaire(){
        LOGGER.info("Vol stationnaire");
    }



}
