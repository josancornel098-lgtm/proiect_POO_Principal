
public class Main {

    // Metoda de cautare a fotbalistilor
    public static String cautaFotbalisti(
            Object[] fotbalisti,
            int goluriMinime,
            int varstaMaxima) {

        StringBuilder rezultat = new StringBuilder();
        boolean gasit = false;

        for (Object obiect : fotbalisti) {

            if (obiect instanceof Fotbalist) {
                Fotbalist f = (Fotbalist) obiect;

                if (f.getGoluri() >= goluriMinime &&
                        f.getVarsta() <= varstaMaxima) {

                    rezultat.append(f).append("\n");
                    gasit = true;
                }
            }
        }

        if (!gasit) {
            return "Nu exista fotbalisti care sa respecte conditiile.";
        }

        return rezultat.toString();
    }

    // Metoda de cautare a inotatorilor
    public static String cautaInotatori(
            Object[] inotatori,
            int medaliiMinime,
            double timpMaxim) {

        StringBuilder rezultat = new StringBuilder();
        boolean gasit = false;

        for (Object obiect : inotatori) {

            if (obiect instanceof Inotator) {
                Inotator i = (Inotator) obiect;

                if (i.getMedalii() >= medaliiMinime &&
                        i.getTimpProba() <= timpMaxim) {

                    rezultat.append(i).append("\n");
                    gasit = true;
                }
            }
        }

        if (!gasit) {
            return "Nu exista inotatori care sa respecte conditiile.";
        }

        return rezultat.toString();
    }

    public static void main(String[] args) {

        // Vector cu 10 fotbalisti
        Object[] fotbalisti = new Fotbalist[10];

        fotbalisti[0] = new Fotbalist(
                "Popescu", "Andrei", 22, 75.0, 180.0,
                "Steaua", "Atacant", 10, 15, 20);

        fotbalisti[1] = new Fotbalist(
                "Ionescu", "Mihai", 25, 80.0, 185.0,
                "Dinamo", "Fundas", 4, 3, 25);

        fotbalisti[2] = new Fotbalist(
                "Marin", "Alex", 21, 72.0, 178.0,
                "Rapid", "Mijlocas", 8, 7, 18);

        fotbalisti[3] = new Fotbalist(
                "Dumitru", "Vlad", 24, 78.0, 182.0,
                "CFR Cluj", "Portar", 1, 0, 22);

        fotbalisti[4] = new Fotbalist(
                "Stan", "Robert", 23, 76.0, 181.0,
                "Steaua", "Atacant", 9, 12, 21);

        fotbalisti[5] = new Fotbalist(
                "Radu", "Cristian", 26, 82.0, 186.0,
                "Dinamo", "Fundas", 5, 2, 26);

        fotbalisti[6] = new Fotbalist(
                "Matei", "Daniel", 20, 70.0, 175.0,
                "Rapid", "Mijlocas", 7, 5, 15);

        fotbalisti[7] = new Fotbalist(
                "Ilie", "George", 27, 85.0, 188.0,
                "CFR Cluj", "Portar", 12, 0, 30);

        fotbalisti[8] = new Fotbalist(
                "Enache", "Paul", 22, 74.0, 179.0,
                "Steaua", "Atacant", 11, 9, 19);

        fotbalisti[9] = new Fotbalist(
                "Tudor", "Stefan", 24, 77.0, 183.0,
                "Dinamo", "Mijlocas", 6, 6, 23);


        // Vector cu 10 inotatori
        Object[] inotatori = new Inotator[10];

        inotatori[0] = new Inotator(
                "Popa", "Maria", 20, 55.0, 165.0,
                "Liber", 5, 58.5, 10, "Steaua");

        inotatori[1] = new Inotator(
                "Vasilescu", "Ana", 22, 58.0, 168.0,
                "Bras", 3, 65.2, 8, "Dinamo");

        inotatori[2] = new Inotator(
                "Georgescu", "Elena", 19, 53.0, 163.0,
                "Fluture", 7, 60.1, 12, "Rapid");

        inotatori[3] = new Inotator(
                "Munteanu", "Ioana", 24, 60.0, 170.0,
                "Spate", 4, 62.3, 9, "Steaua");

        inotatori[4] = new Inotator(
                "Dobre", "Laura", 21, 56.0, 166.0,
                "Liber", 6, 55.8, 11, "Dinamo");

        inotatori[5] = new Inotator(
                "Barbu", "Elisa", 23, 59.0, 169.0,
                "Bras", 2, 68.4, 7, "Rapid");

        inotatori[6] = new Inotator(
                "Neagu", "Bianca", 20, 54.0, 164.0,
                "Fluture", 8, 59.7, 13, "Steaua");

        inotatori[7] = new Inotator(
                "Preda", "Diana", 25, 61.0, 171.0,
                "Spate", 5, 63.9, 10, "Dinamo");

        inotatori[8] = new Inotator(
                "Lazar", "Sofia", 18, 52.0, 162.0,
                "Liber", 3, 57.2, 6, "Rapid");

        inotatori[9] = new Inotator(
                "Nistor", "Eva", 22, 57.0, 167.0,
                "Bras", 4, 66.1, 9, "Steaua");


        // Salvarea datelor in fisiere
        Fisiere.salveazaFotbalisti(fotbalisti);
        Fisiere.salveazaInotatori(inotatori);

        // Citirea datelor din fisiere
        fotbalisti = Fisiere.citesteFotbalisti();
        inotatori = Fisiere.citesteInotatori();


        // MODIFICAT: copii finale pentru pornirea interfetei grafice
        final Object[] fotbalistiFinal = fotbalisti;
        final Object[] inotatoriFinal = inotatori;

        // NOU: pornirea interfetei grafice
        javax.swing.SwingUtilities.invokeLater(() -> {
            new InterfataGrafica(fotbalistiFinal, inotatoriFinal);
        });
    }
}
