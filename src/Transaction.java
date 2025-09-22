public class Transaction {
    private String date;
    private int montant;
    private String src;
    private  String dest;
    public Transaction(String date,int montant,String src,String dest){
        this.date = date;
        this.montant = montant;
        this.src = src;
        this.dest = dest;
    }
    public String getDate(){
        return date;
    }
    public int getMontant(){
        return montant;
    }
    public String getSrc(){
        return src;
    }
    public String getDest(){
        return dest;
    }
}
