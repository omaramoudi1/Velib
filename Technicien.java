public class Technicien extends Ouvrier {
public Technicien(String nom){
    super(nom);
}

 @Override
    public String toString(){
        return "Technicien " + this.nom;
    }
}