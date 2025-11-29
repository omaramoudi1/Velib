package ouvrier;

import control.ControlCenter;

public class Technicien extends Ouvrier {
    private String nom;

    public Technicien(String nom,ControlCenter center) {
        super(center);
        this.nom = nom;
    }

    public String toString() {
        return "Ouvrier " + this.nom;
    }
}