package modele;

import org.junit.Assert;

import org.junit.Before;
import org.junit.Test;

public class TestGrille3D {

    private Grille3D grille;

    @Before
    public void setUp() {

        this.grille = new Grille3D(5,5,5);
    }


    @Test(expected = IllegalArgumentException.class)
    public void testDimensionGrilleNegativePourX() {
        System.out.println("testDimensionGrilleNegativePourX");
        new Grille3D(-1, 5, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDimensionGrilleNegativePourY() {
        System.out.println("testDimensionGrilleNegativePourY");
        new Grille3D(5, -1, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDimensionGrilleNegativePourZ() {
        System.out.println("testDimensionGrilleNegativePourZ");
        new Grille3D(5, 5, -1);
    }

    @Test
    public void testDimensionGrilleJuste() {
        System.out.println("testDimensionGrilleJuste");
        new Grille3D(5, 5, 5);
    }

    @Test
    public void testVerifierEstDansGrille() {
        System.out.println("testVerifierEstDansGrille");
        Assert.assertTrue(grille.estDansGrille(new Case3D(2,2,2)));
        Assert.assertTrue(grille.estDansGrille(new Case3D(0,0,0)));
        Assert.assertTrue(grille.estDansGrille(new Case3D(5,5,5)));
        Assert.assertFalse(grille.estDansGrille(new Case3D(6,5,5)));
        Assert.assertFalse(grille.estDansGrille(new Case3D(5,6,5)));
        Assert.assertFalse(grille.estDansGrille(new Case3D(5,5,6)));
        Assert.assertFalse(grille.estDansGrille(new Case3D(-1,2,2)));
        Assert.assertFalse(grille.estDansGrille(new Case3D(2,-1,2)));
        Assert.assertFalse(grille.estDansGrille(new Case3D(2,2,-1)));
    }




}
