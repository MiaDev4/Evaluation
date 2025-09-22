public class Compte {
    private String numero;
    private int solde;
    public Compte(String numero,int solde){
        this.numero = numero;
        this.solde = solde;
    }
    public  String getNumero(){
        return numero;
    }
    public  int getSolde(){
        return solde;
    }
    public void crediter(int montant){
        solde += montant;
    }
    public void debiter(int montant){
        if (solde<montant)
            solde+=0;
        else{
        solde -=montant;
        }
    }


}
