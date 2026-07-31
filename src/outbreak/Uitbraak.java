package outbreak;

public abstract class Uitbraak {
    private String identificatieCode;  //L'attribut : une donnée qui appartient à L'OBJET, en permanence
    private int aantalGeregistreerdePatienten;

    public Uitbraak (String identificatieCode, int aantalgeregistreerdepatienten){
        this.identificatieCode = identificatieCode;
        // attribut              // Le paramètre : une valeur reçue TEMPORAIREMENT, seulement pendant l'exécution d'une méthode/constructeur
        this.aantalGeregistreerdePatienten = aantalGeregistreerdePatienten;
    }

    public String getIdentificatieCode(){
        return identificatieCode;
    }
    public int getAantalGeregistreerdePatienten (){
        return aantalGeregistreerdePatienten;
    }
}
