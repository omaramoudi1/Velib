public class User {
private float fonds;
private Velo velo;
public User(float fonds){
    this.fonds=fonds;
}
public void retire_velo(Velo velo){
    this.velo=velo;
}

public void depose_velo(){
    this.velo=null;
}

public float getUserBalance(){
    return this.fonds;
}

public void payer(float somme){
    this.fonds=fonds-somme;
}
}