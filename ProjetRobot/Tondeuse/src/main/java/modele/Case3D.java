package modele;

public class Case3D extends Case{
    // Est ce qu'on modifie z ??
    private int z;

    public Case3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public int getZ() {
        return z;
    }

}
