package uitbraak;

import java.util.Map;
import java.util.HashMap;

public class Pandemie implements Meldbaar{
    private Map<BacterieleUitbraak, String> uitbraken;
    //      ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^ ^^^^^^^^^
    //      TYPE (plus complexe,             NOM (choisi par toi)
    //       avec deux types dedans)

    public Pandemie (){
        this.uitbraken = new HashMap<>();
    }

    public Map <BacterieleUitbraak, String> getUitbraken (){
        return uitbraken;
    }

    public int berekenTotaalAantalPatienten (){
        int totaal = 0;
        for (BacterieleUitbraak uitbraak : uitbraken.keySet()) {
            // keySet() renvoie uniquement les clés de la Map (ici, tous les objets BacterieleUitbraak),
            // sans les valeurs associées (les noms d'institutions).
            // La boucle for-each (for (Type variable : collection)) parcourt chaque élément
            // de cette collection un par un, sans avoir besoin d'un index numérique.
            totaal += uitbraak.getAantalGeregistreerdePatienten();
        }
        return totaal;
    }

    @Override
    public void stuurAlert(){

    }

}
