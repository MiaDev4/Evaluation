import java.util.ArrayList;
import java.util.HashMap;

public class Banque {
    private HashMap<String,Compte> comptes = new HashMap<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();
    public void ajouterCompte(String numero,int soldeInitial){
        if (comptes.get(numero)!=null)
            System.out.println("Ce compte existe déjà");

        if (soldeInitial<0)
            System.out.println("Solde initial insuffisant");
        comptes.put(numero,new Compte(numero,soldeInitial));
    }
    public void ajouterTransaction(String date,int montant,String src,String dest){
        Compte sourc = comptes.get(src);
        Compte desti = comptes.get(dest);=
        if (sourc == null|| desti == null)
            System.out.println("Compte source ou Compte destinataire n'existe pas");
        if (sourc.getSolde()<montant)
            System.out.println("Solde insuffisant sur le Compte "+src+" pour effectuer une transaction");
        sourc.debiter(montant);
        desti.crediter(montant);
        transactions.add(new Transaction(date,montant,src,dest));
    }
    public void afficherCompte(){
        for (Compte c:comptes.values()){
            System.out.println(c.getNumero()+" : "+c.getSolde());
        }
    }
    public void afficherTransaction(){
        for (Transaction t: transactions)
            System.out.println("Date: "+t.getDate()+"\nMontant: "+t.getMontant()+"\nSource: "+t.getSrc()+"\nDestinataire: "+t.getDest());
    }

}
