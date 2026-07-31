
package uitbraak;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ViraleUitbraak viraal1 = new ViraleUitbraak("XYZ", 50, Transmissietype.BLOED);
        BacterieleUitbraak bacterieel1 = new BacterieleUitbraak("ABC", 100, 5);
        BacterieleUitbraak bacterieel2 = new BacterieleUitbraak("ABC", 100,3);

        System.out.println(viraal1.getIdentificatieCode() + " - "
                + viraal1.getAantalGeregistreerdePatienten() + " - "
                + viraal1.getTransmissietype());

       Pandemie pandemie = new Pandemie ();
       pandemie.getUitbraken().put(bacterieel1, "sciensano");
       pandemie.getUitbraken().put(bacterieel2, "zorg en gezondheid");
       System.out.println("totaal aantal patienten: " + pandemie.berekenTotaalAantalPatienten());
       ArrayList <BacterieleUitbraak> gesorteerd = pandemie.geefGesorteerdeUitbraken();
       for(BacterieleUitbraak b : gesorteerd){
           System.out.println(b.getIdentificatieCode() + " - incubatie: " + b.getGemiddeldeIncubatieTijd());
       }
    }

}