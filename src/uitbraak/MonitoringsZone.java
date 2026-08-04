package uitbraak;

import java.util.ArrayList;

public class MonitoringsZone {
    private String zonecode;
    private String naam;
    private ArrayList <Uitbraak> uitbraken;

    public MonitoringsZone(String zonecode, String naam) {
        this.zonecode = zonecode;
        this.naam = naam;
        this.uitbraken = new ArrayList<>();
    }

    public void voegUitbraakToe (Uitbraak uitbraak){
                                // type // nom de lattribut (attribut temporaire)
        uitbraken.add(uitbraak);
       //attribut liste //attribut temporaire
    }

    public String getZoneCode (){
        return zonecode;
    }
    public String getNaam (){
        return naam;
    }
}
