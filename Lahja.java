public class Lahja {
private String tuote;
private String saaja;
private double hinta;
    
    public Lahja(String tuote, String saaja, double hinta) {
        this.tuote = tuote;
        this.saaja = saaja;
        this.hinta = hinta;
    }
    //Getterit
    public String getTuote() {
        return tuote;
    }
    public String getSaaja() {
        return saaja;
    }
    public double getHinta() {
        return hinta;
    }
    //Setterit
    public void setTuote(String tuote) {
        this.tuote = tuote;
    }
    public void setSaaja(String saaja) {
        this.saaja = saaja;
    }
    public void setHinta(double hinta) {
        this.hinta = hinta;
    } 
}