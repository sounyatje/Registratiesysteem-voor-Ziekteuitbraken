package uitbraak;

public class BacterieleUitbraak extends Uitbraak implements Comparable <BacterieleUitbraak>{
    private int gemiddeldeIncubatieTijd;

    public BacterieleUitbraak(String indentificatieCode, int aantalGeregistreerdePatienten, int gemiddeldeIncubatieTijd) {
        super(indentificatieCode, aantalGeregistreerdePatienten);
        this.gemiddeldeIncubatieTijd = gemiddeldeIncubatieTijd;
    }

    public int getGemiddeldeIncubatieTijd() {
        return gemiddeldeIncubatieTijd;
    }
  @Override
    public int compareTo (BacterieleUitbraak other){
        return this.getGemiddeldeIncubatieTijd() - other.getGemiddeldeIncubatieTijd();
  }
}
