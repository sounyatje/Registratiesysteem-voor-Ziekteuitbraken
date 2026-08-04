package uitbraak;
import java.util.Objects;
import java.io.Serializable;

public abstract class Uitbraak implements Serializable {
    private String identificatieCode;  //L'attribut : une donnée qui appartient à L'OBJET, en permanence
    private int aantalGeregistreerdePatienten;

    public Uitbraak(String identificatieCode, int aantalgeregistreerdepatienten) {
        this.identificatieCode = identificatieCode;
        // attribut              // Le paramètre : une valeur reçue TEMPORAIREMENT, seulement pendant l'exécution d'une méthode/constructeur
        this.aantalGeregistreerdePatienten = aantalGeregistreerdePatienten;
    }

    public String getIdentificatieCode() {
        return identificatieCode;
    }

    public int getAantalGeregistreerdePatienten() {
        return aantalGeregistreerdePatienten;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        //this object actuel
        if (!(obj instanceof Uitbraak)) return false;
        Uitbraak other = (Uitbraak) obj;
        //instanceof gère automatiquement obj == null → si obj est null,
        // ça renvoie directement false, pas besoin de vérifier ça séparément
        return identificatieCode.equals(other.identificatieCode)
                && aantalGeregistreerdePatienten == other.aantalGeregistreerdePatienten;
        //.equals() pour comparer du texte (identificatieCode) — jamais == pour des String
        //== pour comparer un nombre entier (aantalGeregistreerdePatienten), un type primitif
    }

    @Override
    public int hashCode (){
        return Objects.hash(identificatieCode, aantalGeregistreerdePatienten);
    }
}

