package uitbraak;

import java.util.ArrayList;
import java.io.Serializable;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class MonitoringsZone implements Serializable {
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

    public int geefPatientenPerUitbraak(String identificatieCode)throws UitbraakNietGevondenException {
       for(Uitbraak uitbraak: uitbraken){
           if (uitbraak.getIdentificatieCode().equals(identificatieCode)){
               return uitbraak.getAantalGeregistreerdePatienten();
           }
       }
        throw new UitbraakNietGevondenException("Geen uitbraak gevonden met code: " + identificatieCode);
    }

    public void archiveerZoneData (){
        try {
            FileOutputStream fileOut = new FileOutputStream(zonecode + ".ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(this);
            out.close();
            fileOut.close();
            System.out.println("zone opgeslagen in: " + zonecode + ".ser");
        } catch (IOException e) {
            System.out.println("fout bij het opslaan: " + e.getMessage());
        }
    }
}
