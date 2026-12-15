
public class SportivIndividual extends Sportiv implements Sport {

    private String disciplina;
    private String tara;
    private int aniExperienta;
    private int numarCompetitii;
    private int anDebut;

    // Constructor fara argumente
    public SportivIndividual() {
        super();

        this.disciplina = "";
        this.tara = "";
        this.aniExperienta = 0;
        this.numarCompetitii = 0;
        this.anDebut = 0;
    }

    // Constructor cu toate argumentele
    public SportivIndividual(
            String nume, String prenume, int varsta,
            String disciplina, String tara,
            int aniExperienta, int numarCompetitii,
            int anDebut) {

        super(nume, prenume, varsta);

        this.disciplina = disciplina;
        this.tara = tara;
        this.aniExperienta = aniExperienta;
        this.numarCompetitii = numarCompetitii;
        this.anDebut = anDebut;
    }

    // Constructor de copiere
    public SportivIndividual(SportivIndividual altul) {
        super(altul);

        this.disciplina = altul.disciplina;
        this.tara = altul.tara;
        this.aniExperienta = altul.aniExperienta;
        this.numarCompetitii = altul.numarCompetitii;
        this.anDebut = altul.anDebut;
    }

    // Getteri
    public String getDisciplina() {
        return disciplina;
    }

    public String getTara() {
        return tara;
    }

    public int getAniExperienta() {
        return aniExperienta;
    }

    public int getNumarCompetitii() {
        return numarCompetitii;
    }

    public int getAnDebut() {
        return anDebut;
    }

    // Setteri
    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public void setTara(String tara) {
        this.tara = tara;
    }

    public void setAniExperienta(int aniExperienta) {
        this.aniExperienta = aniExperienta;
    }

    public void setNumarCompetitii(int numarCompetitii) {
        this.numarCompetitii = numarCompetitii;
    }

    public void setAnDebut(int anDebut) {
        this.anDebut = anDebut;
    }

    // Implementarea primei metode din interfata Sport
    @Override
    public void practicaSportul() {
        System.out.println(
                getPrenume() + " practica " + disciplina
        );
    }

    // Implementarea celei de-a doua metode din interfata Sport
    @Override
    public void afiseazaDetalii() {
        System.out.println(this);
    }

    // Metoda de afisare
    @Override
    public String toString() {
        return "SPORTIV INDIVIDUAL: " + super.toString() +
                ", Disciplina: " + disciplina +
                ", Tara: " + tara +
                ", Ani experienta: " + aniExperienta +
                ", Competitii: " + numarCompetitii +
                ", An debut: " + anDebut;
    }
}
