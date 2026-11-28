package interfaces;

import enumerations.EDeplacement;



//Application du design pattern strategy


public interface IDeplacements {
    EDeplacement choisirPositionSuivante(IRobot tondeuse);

}
