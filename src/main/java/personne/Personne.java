package personne;

import control.ControlCenter;

public abstract class Personne {
protected String nom;

public Personne(String nom){
    this.nom=nom;
}

public abstract void retire_velo();

public abstract String toString();
}
