package modele;

import enumerations.EDirection;
import enumerations.EDiagonale;
import exceptions.DeplacementException;
import enumerations.EDeplacement;
import org.junit.Assert;
import org.junit.Test;
import strategy.DeplacementDrone;

public class TestDeplacementDrone {


    //test methode executer
    @Test
    public void testExecuterAvanceToutesDirection() throws DeplacementException {
        EDirection[] directions = {
                EDirection.NORTH, EDirection.EAST, EDirection.SOUTH, EDirection.WEST
        };
        int[][] positionsAttendues = {
                {2, 1}, {3, 2}, {2, 3}, {1, 2}
        };

        for (int i = 0; i < directions.length; i++) {
            Grille3D grille = new Grille3D(5, 5, 5);
            Case3D caseInitiale = new Case3D(2, 2, 0);
            Case3D caseFinale = new Case3D(2, 2, 1);
            Drone drone = new Drone(grille, caseInitiale, caseFinale, directions[i]);

            new DeplacementDrone(drone).executer(EDeplacement.A);

            Assert.assertEquals(positionsAttendues[i][0], drone.getCaseFinale().getX());
            Assert.assertEquals(positionsAttendues[i][1], drone.getCaseFinale().getY());
            Assert.assertEquals(directions[i], drone.getSens());
        }
    }

    @Test
    public void testExecuterTourneDroiteTouteDirection() throws DeplacementException {
        EDirection[] directions = {
                EDirection.NORTH, EDirection.EAST, EDirection.SOUTH, EDirection.WEST
        };
        EDirection[] directionsAttendues = {
                EDirection.EAST, EDirection.SOUTH, EDirection.WEST, EDirection.NORTH
        };

        for (int i = 0; i < directions.length; i++) {
            Grille3D grille = new Grille3D(5, 5, 5);
            Case3D caseInitiale = new Case3D(2, 2, 0);
            Case3D caseFinale = new Case3D(2, 2, 1);
            Drone drone = new Drone(grille, caseInitiale, caseFinale, directions[i]);

            new DeplacementDrone(drone).executer(EDeplacement.D);

            Assert.assertEquals(directionsAttendues[i], drone.getSens());
            Assert.assertEquals(2, drone.getCaseFinale().getX());
            Assert.assertEquals(2, drone.getCaseFinale().getY());
        }
    }

    @Test
    public void testExecuterTourneGaucheToutesDirection() throws DeplacementException {
        EDirection[] directions = {
                EDirection.NORTH, EDirection.EAST, EDirection.SOUTH, EDirection.WEST
        };
        EDirection[] directionsAttendues = {
                EDirection.WEST, EDirection.NORTH, EDirection.EAST, EDirection.SOUTH
        };

        for (int i = 0; i < directions.length; i++) {
            Grille3D grille = new Grille3D(5, 5, 5);
            Case3D caseInitiale = new Case3D(2, 2, 0);
            Case3D caseFinale = new Case3D(2, 2, 1);
            Drone drone = new Drone(grille, caseInitiale, caseFinale, directions[i]);

            new DeplacementDrone(drone).executer(EDeplacement.G);

            Assert.assertEquals(directionsAttendues[i], drone.getSens());
            Assert.assertEquals(2, drone.getCaseFinale().getX());
            Assert.assertEquals(2, drone.getCaseFinale().getY());
        }
    }

    @Test(expected = DeplacementException.class)
    public void testExecuterAvanceHorsGrille() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(5, 2, 0);
        Case3D caseFinale = new Case3D(5, 2, 1);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.EAST);
        new DeplacementDrone(drone).executer(EDeplacement.A);
    }


    //test methode decoller
    @Test
    public void testDecollerDepuisLeSol() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);

        new DeplacementDrone(drone).decoller();

        Assert.assertEquals(2, drone.getCaseActuelle().getX());
        Assert.assertEquals(3, drone.getCaseActuelle().getY());
        Assert.assertEquals(1, drone.getCaseActuelle().getZ());
    }

    @Test(expected = DeplacementException.class)
    public void testDecollerDejaEnLair() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);
        drone.setCaseActuelle(new Case3D(2, 3, 1));

        new DeplacementDrone(drone).decoller();
    }


    //test methode monter
    @Test
    public void testMonterBonCas() throws DeplacementException {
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
    

    @Test(expected = DeplacementException.class)
    public void testMonterAvecZEgaleAZero() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);
        drone.setCaseActuelle(new Case3D(2, 3, 0));

        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);
        deplacementDrone.monter();
    }


    //test methode tourner
    @Test
    public void testTournerADroiteToutesDirections() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        DeplacementDrone deplacementDrone;

        Drone droneNorth = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);
        deplacementDrone = new DeplacementDrone(droneNorth);
        deplacementDrone.tourner(EDeplacement.D);
        Assert.assertEquals(EDirection.EAST, droneNorth.getSens());

        Drone droneEast = new Drone(grille, caseInitiale, caseFinale, EDirection.EAST);
        deplacementDrone = new DeplacementDrone(droneEast);
        deplacementDrone.tourner(EDeplacement.D);
        Assert.assertEquals(EDirection.SOUTH, droneEast.getSens());

        Drone droneSouth = new Drone(grille, caseInitiale, caseFinale, EDirection.SOUTH);
        deplacementDrone = new DeplacementDrone(droneSouth);
        deplacementDrone.tourner(EDeplacement.D);
        Assert.assertEquals(EDirection.WEST, droneSouth.getSens());

        Drone droneWest = new Drone(grille, caseInitiale, caseFinale, EDirection.WEST);
        deplacementDrone = new DeplacementDrone(droneWest);
        deplacementDrone.tourner(EDeplacement.D);
        Assert.assertEquals(EDirection.NORTH, droneWest.getSens());
    }

    @Test
    public void testTournerAGaucheToutesDirections() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        DeplacementDrone deplacementDrone;

        Drone droneNorth = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);
        deplacementDrone = new DeplacementDrone(droneNorth);
        deplacementDrone.tourner(EDeplacement.G);
        Assert.assertEquals(EDirection.WEST, droneNorth.getSens());

        Drone droneWest = new Drone(grille, caseInitiale, caseFinale, EDirection.WEST);
        deplacementDrone = new DeplacementDrone(droneWest);
        deplacementDrone.tourner(EDeplacement.G);
        Assert.assertEquals(EDirection.SOUTH, droneWest.getSens());

        Drone droneSouth = new Drone(grille, caseInitiale, caseFinale, EDirection.SOUTH);
        deplacementDrone = new DeplacementDrone(droneSouth);
        deplacementDrone.tourner(EDeplacement.G);
        Assert.assertEquals(EDirection.EAST, droneSouth.getSens());

        Drone droneEast = new Drone(grille, caseInitiale, caseFinale, EDirection.EAST);
        deplacementDrone = new DeplacementDrone(droneEast);
        deplacementDrone.tourner(EDeplacement.G);
        Assert.assertEquals(EDirection.NORTH, droneEast.getSens());
    }

    @Test(expected = DeplacementException.class)
    public void testTournerAvecSensNull() throws DeplacementException {
        Grille3D grille = new Grille3D(5, 5, 5);
        Case3D caseInitiale = new Case3D(2, 3, 0);
        Case3D caseFinale = new Case3D(3, 3, 3);
        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);

        new DeplacementDrone(drone).tourner(EDeplacement.A);
    }



    //test methode atterir
    @Test (expected = DeplacementException.class)
    public void testAtterrirAvecZEgaleAZero() throws DeplacementException {
        System.out.println("testAtterrirAvecZEgaleAZero");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);

        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.atterrir();
    }

    @Test
    public void testAtterrirAvecZSuperieurAZero() throws DeplacementException {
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

    @Test
    public void testAtterrirAuPointDeDepart() throws DeplacementException {
        System.out.println("testAtterrirAuPointDeDepart");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D caseInitiale = new Case3D(0,0,0);
        Case3D caseFinale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, caseInitiale, caseFinale, EDirection.NORTH);

        Case3D nouvelleCase = new Case3D(2, 2, 2);
        drone.setCaseActuelle(nouvelleCase);

        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.atterrir(true);

        Assert.assertEquals(caseInitiale.getX(), drone.getCaseActuelle().getX());
        Assert.assertEquals(caseInitiale.getY(), drone.getCaseActuelle().getY());
        Assert.assertEquals(0, drone.getCaseActuelle().getZ());
    }


    //test methode descendre
    @Test (expected = DeplacementException.class)
    public void testDescendreAvecZEgaleAZero() throws DeplacementException {
        System.out.println("testDescendreAvecZEgaleAZero");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);

        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.descendre();
    }

    @Test (expected = DeplacementException.class)
    public void testDescendreAvecZEgaleAUn() throws DeplacementException {
        System.out.println("testDescendreAvecZEgaleAUn");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);

        drone.setCaseActuelle(new Case3D(0, 0, 1));
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.descendre();
    }

    @Test
    public void testDescendreAvecZSuperieurAUn() throws DeplacementException {
        System.out.println("testDescendreAvecZSuperieurAUn");
        Grille3D grille = new Grille3D(5,5,5);
        Case3D case_initiale = new Case3D(0,0,0);
        Case3D case_finale = new Case3D(3,3,3);

        Drone drone = new Drone(grille, case_initiale, case_finale, EDirection.NORTH);

        drone.setCaseActuelle(new Case3D(0, 0, 2));
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.descendre();

        Assert.assertEquals(0, drone.getCaseActuelle().getX());
        Assert.assertEquals(0, drone.getCaseActuelle().getY());
        Assert.assertEquals(1, drone.getCaseActuelle().getZ());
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
    public void testDeplacerCoordonneesDecollePuisMonte() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(0,0,3);

        Assert.assertEquals(3, drone.getCaseActuelle().getZ());
    }

    @Test
    public void testDeplacerCoordonneesDescendAtterrit() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        drone.setCaseActuelle(new Case3D(0,0,3));
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(0,0,0);

        Assert.assertEquals(0, drone.getCaseActuelle().getZ());
    }

    @Test
    public void testDeplacerCoordonneesTourneEst() throws DeplacementException {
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
    public void testDeplacerCoordonneesTourneSud() throws DeplacementException {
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
    public void testDeplacerCoordonneesHorsGrille() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerCoordonnees(6,0,0);
    }

    @Test
    public void testDeplacerDiagonalementAvantGaucheLeNord() throws DeplacementException {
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
    public void testDeplacerDiagonalementAvantDroiteLeNord() throws DeplacementException {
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
    public void testDeplacerDiagonalementHorsGrille() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(0,0,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerDiagonalement(EDiagonale.AVANT_GAUCHE);
    }

    @Test (expected = DeplacementException.class)
    public void testDeplacerDiagonalementRefuseNulle() throws DeplacementException {
        Grille3D grille = new Grille3D(5,5,5);
        Drone drone = new Drone(grille,
                new Case3D(2,2,0),
                new Case3D(3,3,3),
                EDirection.NORTH);
        DeplacementDrone deplacementDrone = new DeplacementDrone(drone);

        deplacementDrone.deplacerDiagonalement(null);
    }
}
