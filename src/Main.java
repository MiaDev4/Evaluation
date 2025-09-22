public class Main {
    public static void main(String[] args) {
        Banque BCEAO = new Banque();
        BCEAO.ajouterCompte("NA17",1000);
        BCEAO.ajouterCompte("NF10",9000);
        BCEAO.ajouterCompte("NF15",6000);

        BCEAO.ajouterTransaction("2025-06-23",2000,"NA17","NF10");
        BCEAO.ajouterTransaction("2025-05-22",1000,"NF10","NA17");

        System.out.println("Solde après transaction: ");
        BCEAO.afficherCompte();

        System.out.println("L'historique des transactions");
        BCEAO.afficherTransaction();


    }
}