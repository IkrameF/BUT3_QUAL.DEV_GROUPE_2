package modele;

import enumerations.EDirection;
import exceptions.DeplacementException;
import org.junit.Assert;
import org.junit.Test;
import strategy.DeplacementDrone;

public class TestDeplacementDrone {

    @Test
    public void testDecolerDepuisLeSol() {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);

        new DeplacementDrone(drone).decoler();

        Assert.assertEquals(2, drone.getCaseActuelle().getX());
        Assert.assertEquals(3, drone.getCaseActuelle().getY());
        Assert.assertEquals(1, drone.getCaseActuelle().getZ());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDecolerAlorsQueLeDroneEstDejaEnLAir() {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);
        drone.setCaseActuelle(new Case3D(2, 3, 1));

        new DeplacementDrone(drone).decoler();
    }

    @Test
    public void testMonter() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);
        drone.setCaseActuelle(new Case3D(2, 3, 2));

        new DeplacementDrone(drone).monter();

        Assert.assertEquals(2, drone.getCaseActuelle().getX());
        Assert.assertEquals(3, drone.getCaseActuelle().getY());
        Assert.assertEquals(3, drone.getCaseActuelle().getZ());
    }

    @Test(expected = DeplacementException.class)
    public void testMonterHorsDesLimitesDeLaGrille() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);
        drone.setCaseActuelle(new Case3D(2, 3, 5));

        new DeplacementDrone(drone).monter();
    }


    @Test (expected = IllegalArgumentException.class)
    public void testAtterrirAvecZEgaleAZero() {
        System.out.println("testAtterrirAvecZEgaleAZero");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);

        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.atterrir();
    }

    @Test
    public void testAtterrirAvecZSuperieurAZero() {
        System.out.println("testatterrirAvecZSuperieurAZero");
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
}
