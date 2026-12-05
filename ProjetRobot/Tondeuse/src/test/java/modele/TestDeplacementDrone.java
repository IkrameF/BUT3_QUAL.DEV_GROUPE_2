package modele;

import enumerations.EDirection;
import org.junit.Assert;
import org.junit.Test;
import strategy.DeplacementDrone;

public class TestDeplacementDrone {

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
