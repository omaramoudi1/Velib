public class User {
private float fonds;
private Velo velo;
private int tours_restants;
private String nom;
public User(float fonds,String nom){
    this.fonds=fonds;
    tours_restants=0;
    this.nom=nom;
}
public void retire_velo(Velo velo,int tours_restants){
    this.velo=velo;
    this.tours_restants=tours_restants;
}
public void decrement_tours_restants(){
        tours_restants-=1;  
}

public Velo depose_velo(){
    Velo vel=this.velo;
    this.velo=null;
    return vel;
}

public float getUserBalance(){
    return this.fonds;
}

public void payer(float somme){
    this.fonds=fonds-somme;
}

public int get_nb_tour_restants(){
    return this.tours_restants;
}

@Override
    public String toString(){
        return "User" + this.nom;
    }
}
