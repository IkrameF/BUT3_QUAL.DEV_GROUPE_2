package modele;

import enumerations.EDirection;
import org.junit.Assert;
import org.junit.Test;

public class TestDrone {

    @Test
    public void testBonConstructeur() {
        System.out.println("testBonConstructeur");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(2,2,2);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);
        Assert.assertNotNull(drone);
        Assert.assertEquals(drone.getCaseInitiale(), drone.getCaseActuelle());
    }

    // Test pour les variables du constructeur null
    @Test(expected = IllegalArgumentException.class)
    public void testGrilleNull() {
        System.out.println("testGrilleNull");
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(2,2,2);

        new Drone(null, case_initiale, case_finale, EDirection.NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCaseInitialeNull() {
        System.out.println("testCaseInitialeNull");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_finale = new Case3D(2,2,2);

        new Drone(grille, null, case_finale, EDirection.NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCaseFinaleNull() {
        System.out.println("testCaseFinaleNull");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);

        new Drone(grille, case_initiale, null, EDirection.NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSensNull() {
        System.out.println("testSensNull");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(2,2,2);

        new Drone(grille, case_initiale, case_finale, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCaseInitialeDansLesAirs() {
        System.out.println("testCaseInitialeDansLesAirs");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,1);
        Case3D case_finale = new Case3D(2,2,2);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCaseInitialeDansGrille() {
        System.out.println("testCaseInitialeDansGrille");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(6,0,0);
        Case3D case_finale = new Case3D(2,2,2);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCaseFinaleDansGrille() {
        System.out.println("testCaseFinaleDansGrille");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(2,6,2);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);
    }




}
