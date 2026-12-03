package modele;

public class Grille3D extends Grille {
    private int x; // ligne
    private int y; // colonne
    private int z; // hauteur


    // initialise une grille 2D avec ligne et colonne et on ajoute la hauteur pour la 3D
    public Grille3D(int ligne, int colonne, int hauteur) {
        super(ligne, colonne);
        if(ligne < 0 || colonne < 0 || hauteur < 0) {
            throw new IllegalArgumentException("Les dimensions de la grille doivent être positives.");
        }
        this.x = ligne;
        this.y = colonne;
        this.z = hauteur;
    }

    public int getLigne() {
        return x;
    }

    public int getColonne() {
        return y;
    }

    public int getHauteur() {
        return z;
    }

    public boolean estDansGrille(Case3D case3D) {
        return case3D.getX() >= 0 && case3D.getX() <= getLigne() && case3D.getY() >= 0 && case3D.getY() <= getColonne() && case3D.getZ() >= 0 && case3D.getZ() <= getHauteur();
    }

}
