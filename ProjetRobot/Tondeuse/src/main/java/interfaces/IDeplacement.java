package interfaces;

import enumerations.EDeplacement;
import exceptions.DeplacementException;

public interface IDeplacement {
    void executer(EDeplacement deplacement) throws DeplacementException;
}
