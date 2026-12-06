package modele;

import enumerations.EDirection;
import interfaces.IRobot;

public class Drone implements IRobot {
    private Grille3D grille;
    private Case3D caseInitiale;
    private Case3D caseFinale;
    private Case3D caseActuelle;
    private EDirection sens;

    public Drone(Grille3D grille, Case3D caseInitiale, Case3D caseFinale, EDirection sens) {
        if(grille == null || caseInitiale == null || caseFinale == null || sens == null){
            throw new IllegalArgumentException("Les arguments ne peuvent pas être nuls");
        }

        this.grille = grille;
        this.setCaseFinale(caseFinale);
        this.setCaseInitiale(caseInitiale);
        this.setCaseActuelle(caseInitiale);
        this.sens = sens;
    }

    @Override
    public EDirection getSens(){
        return this.sens;
    }

    @Override
    public void setSens(EDirection sens){
        if(sens==null){
            throw new IllegalArgumentException("Le drone doit avoir un sens definis");
        }
        this.sens = sens;
    }

    @Override
    public Case3D getCaseFinale(){
        return this.caseFinale;
    }

    @Override
    public void setCaseFinale(Case caseFinale){
        if(!grille.estDansGrille((Case3D)caseFinale)){
            throw new IllegalArgumentException("La case finale doit être dans la grille");
        }
        this.caseFinale = (Case3D) caseFinale;
    }

    public void setCaseInitiale(Case3D caseInitiale){
        if(!grille.estDansGrille(caseInitiale)){
            throw new IllegalArgumentException("La case initiale doit être dans la grille");
        }
        if(caseInitiale.getZ() > 0){
            throw new IllegalArgumentException("La case initiale ne peut pas être déjà dans les airs (z > 0)");
        }
        this.caseInitiale = (Case3D) caseInitiale;
    }

    public Case3D getCaseInitiale(){
        return this.caseInitiale;
    }

    public void setCaseActuelle(Case3D caseActuelle){
        if(!grille.estDansGrille(caseActuelle)){
            throw new IllegalArgumentException("La case actuelle doit être dans la grille");
        }
        this.caseActuelle = caseActuelle;
    }

    public Case3D getCaseActuelle(){
        return this.caseActuelle;
    }

    @Override
    public Grille3D getGrille(){
        return this.grille;
    }



}
