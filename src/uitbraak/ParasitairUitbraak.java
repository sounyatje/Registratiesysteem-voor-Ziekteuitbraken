package uitbraak;

public class ParasitairUitbraak extends Uitbraak implements Meldbaar{
    private String naamDrager;

    public ParasitairUitbraak (String identificatieCode, int aantalGeregistreerdePatienten, String naamDrager){
        super(identificatieCode, aantalGeregistreerdePatienten);
        this.naamDrager = naamDrager;
    }

    public String getNaamDrager() {
        return naamDrager;
    }

    @Override
    public void stuurAlert(){

    }
}
