package modele;

import enumerations.EDirection;
import enumerations.EDiagonale;
import exceptions.DeplacementException;
import org.junit.Assert;
import org.junit.Test;
import strategy.DeplacementDrone;

public class TestDeplacementDrone {

    @Test (expected = IllegalArgumentException.class)
    public void testAtterrirAvecZEgaleAZero() {
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);

        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.atterrir();
    }

    @Test
    public void testAtterrirAvecZSuperieurAZero() {
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);

        Case3D nouvelleCase = new Case3D(0, 0, 1);
        drone.setCaseActuelle(nouvelleCase);

        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.atterrir();

        Assert.assertEquals(case_initiale.getX(), drone.getCaseActuelle().getX());
        Assert.assertEquals(case_initiale.getY(), drone.getCaseActuelle().getY());
        Assert.assertEquals(0, drone.getCaseActuelle().getZ());
    }

    @Test
    public void testDeplacerCoordonnees() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);
        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(2,3,1);

        Assert.assertEquals(2, drone.getCaseActuelle().getX());
        Assert.assertEquals(3, drone.getCaseActuelle().getY());
        Assert.assertEquals(1, drone.getCaseActuelle().getZ());
    }

    @Test
    public void testDeplacerCoordonneesTourneVersEst() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(2,0,0);

        Assert.assertEquals(EDirection.EAST, drone.getSens());
    }

    @Test
    public void testDeplacerCoordonneesTourneVersSud() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.EAST);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(0,3,0);

        Assert.assertEquals(EDirection.SOUTH, drone.getSens());
    }

    @Test
    public void testDeplacerCoordonneesDescend() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        drone.setCaseActuelle(new Case3D(0,0,3));
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(0,0,1);

        Assert.assertEquals(1, drone.getCaseActuelle().getZ());
    }

    @Test (expected = DeplacementException.class)
    public void testDeplacerCoordonneesRefuseLesCoordonneesHorsGrille() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(6,0,0);
    }

    @Test
    public void testDeplacerDiagonalementAvantGaucheVersLeNord() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(2,2,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerDiagonalement(EDiagonale.AVANT_GAUCHE);

        Assert.assertEquals(1, drone.getCaseActuelle().getX());
        Assert.assertEquals(1, drone.getCaseActuelle().getY());
        Assert.assertEquals(EDirection.NORTH, drone.getSens());
    }

    @Test
    public void testDeplacerDiagonalementAvantDroiteVersLeNord() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(2,2,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerDiagonalement(EDiagonale.AVANT_DROITE);

        Assert.assertEquals(3, drone.getCaseActuelle().getX());
        Assert.assertEquals(1, drone.getCaseActuelle().getY());
    }

    @Test (expected = DeplacementException.class)
    public void testDeplacerDiagonalementRefuseLesCoordonneesHorsGrille() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerDiagonalement(EDiagonale.AVANT_GAUCHE);
    }

    @Test (expected = DeplacementException.class)
    public void testDeplacerDiagonalementRefuseUneValeurNulle() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(2,2,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerDiagonalement(null);
    }
}
