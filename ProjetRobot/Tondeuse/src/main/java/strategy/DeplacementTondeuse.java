package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IDeplacement;
import interfaces.IRobot;

import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static enumerations.EDirection.WEST;

public class DeplacementTondeuse implements IDeplacement {

    private final IRobot tondeuse;

    public DeplacementTondeuse(IRobot tondeuse) {
        this.tondeuse = tondeuse;
    }
    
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

    private void deplacerADroite() {
        switch (tondeuse.getSens()) {
            case NORTH:
                tondeuse.setSens(EAST);
                break;
            case EAST:
                tondeuse.setSens(SOUTH);
                break;
            case WEST:
                tondeuse.setSens(NORTH);
                break;
            case SOUTH:
                tondeuse.setSens(WEST);
                break;
            default:
                break;
        }
    }

    private void deplacerAGauche() {
        switch (tondeuse.getSens()) {
            case NORTH:
                tondeuse.setSens(WEST);
                break;
            case EAST:
                tondeuse.setSens(NORTH);
                break;
            case WEST:
                tondeuse.setSens(SOUTH);
                break;
            case SOUTH:
                tondeuse.setSens(EAST);
                break;
            default:
                break;
        }
    }

    private void deplacerEnAvant() throws DeplacementException {
        int x = tondeuse.getCaseFinale().getX();
        int y = tondeuse.getCaseFinale().getY();
        switch (tondeuse.getSens()) {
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
            tondeuse.setCaseFinale(tondeuse.getGrille().getCase(x, y));
        } catch (IndexOutOfBoundsException e) {
            throw new DeplacementException("Déplacement Impossible !");
        }
    }
}
