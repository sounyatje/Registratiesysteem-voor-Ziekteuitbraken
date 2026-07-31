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

    @Override
    public void stuurAlert(){

    }
}
