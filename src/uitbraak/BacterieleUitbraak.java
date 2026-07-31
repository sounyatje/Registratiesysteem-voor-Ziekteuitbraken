package uitbraak;

public class BacterieleUitbraak extends Uitbraak{
    private int gemiddeldeIncubatieTijd;

    public BacterieleUitbraak(String indentificatieCode, int aantalGeregistreerdePatienten, int gemiddeldeIncubatieTijd) {
        super(indentificatieCode, aantalGeregistreerdePatienten);
        this.gemiddeldeIncubatieTijd = gemiddeldeIncubatieTijd;
    }

    public int getGemiddeldeIncubatieTijd() {
        return gemiddeldeIncubatieTijd;
    }
}
