
package uitbraak;

public class Main {
    public static void main(String[] args) {
        ViraleUitbraak viraal1 = new ViraleUitbraak("XYZ", 50, Transmissietype.BLOED);
        BacterieleUitbraak bacterieel1 = new BacterieleUitbraak("ABC", 100, 5);
        BacterieleUitbraak bacterieel2 = new BacterieleUitbraak("ABC", 100,3);

        System.out.println(viraal1.getIdentificatieCode() + " - "
                + viraal1.getAantalGeregistreerdePatienten() + " - "
                + viraal1.getTransmissietype());

    }

}