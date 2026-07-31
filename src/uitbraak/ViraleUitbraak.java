package uitbraak;

public class ViraleUitbraak extends Uitbraak{
    private Transmissietype transmissietype;

    public ViraleUitbraak (String identificatieCode, int aantalGeregistreerdePatienten, Transmissietype transmissietype){
        super(identificatieCode, aantalGeregistreerdePatienten);
        this.transmissietype = transmissietype;
    }

    public Transmissietype getTransmissietype() {
        return transmissietype;
    }
}
