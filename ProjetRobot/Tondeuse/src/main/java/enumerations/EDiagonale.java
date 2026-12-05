package enumerations;

public enum EDiagonale {
    AVANT_GAUCHE(1),
    AVANT_DROITE(1);

    private final int nombreCases;

    public int getNombreCases(){
        return nombreCases;
    }

    EDiagonale(int nombreCases){
        this.nombreCases=nombreCases;
    }

}
