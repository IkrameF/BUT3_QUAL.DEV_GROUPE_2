package strategy;


import enumerations.EDeplacement;
import interfaces.IDeplacements;
import interfaces.IRobot;

import java.util.Random;

public class DeplacementAleatoire implements IDeplacements {
    private final Random random = new Random();
    //on recupere les positions possible de deplacement
    private final EDeplacement[] instructions = EDeplacement.values();

    @Override
    public EDeplacement choisirPositionSuivante(IRobot tondeuse) {
        //on renvoit une position aleatoire parmis la liste instructions
        return instructions[random.nextInt(instructions.length)];
    }
}
