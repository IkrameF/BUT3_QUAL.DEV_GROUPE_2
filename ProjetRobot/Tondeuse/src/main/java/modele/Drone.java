package modele;

import enumerations.EDirection;
import interfaces.IRobot;

public class Drone implements IRobot {
    private Grille3D grille;
    private Case3D caseInitiale;
    private Case3D caseFinale;
    private EDirection sens;

    public Drone(Grille3D grille, Case3D caseInitiale, Case3D caseFinale, EDirection sens) {
        if(grille == null || caseInitiale == null || caseFinale == null || sens == null){
            throw new IllegalArgumentException("Les arguments ne peuvent pas être nuls");
        }
        if(caseInitiale.getZ() > 0){
            throw new IllegalArgumentException("La case initiale ne peut pas être déjà dans les airs (z > 0)");
        }
        if(!grille.estDansGrille(caseInitiale) || !grille.estDansGrille(caseFinale)){
            throw new IllegalArgumentException("Les cases (initiale et finale) doivent être dans la grille");
        }
        this.grille = grille;
        this.caseInitiale = caseInitiale;
        this.caseFinale = caseFinale;
        this.sens = sens;
    }

    @Override
    public EDirection getSens(){
        return this.sens;
    }

    @Override
    public void setSens(EDirection sens){
        this.sens = sens;
    }

    @Override
    public Case3D getCaseFinale(){
        return this.caseFinale;
    }

    @Override
    public void setCaseFinale(Case caseFinale){
        this.caseFinale = (Case3D) caseFinale;
    }

    @Override
    public Grille3D getGrille(){
        return this.grille;
    }



}
