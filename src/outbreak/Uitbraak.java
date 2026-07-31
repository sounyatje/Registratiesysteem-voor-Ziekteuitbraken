package outbreak;

public abstract class Uitbraak {
    private String identificatieCode;
    private int aantalGeregistreerdePatienten;

    public Uitbraak (String identificatieCode, int aantalgeregistreerdepatienten){
        this.identificatieCode = identificatieCode;
        this.aantalGeregistreerdePatienten = aantalGeregistreerdePatienten;
    }
}
