
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Fisiere {

    private static final String FISIER_FOTBALISTI = "fotbalisti.txt";
    private static final String FISIER_INOTATORI = "inotatori.txt";

    // Salvarea fotbalistilor in fisier
    public static void salveazaFotbalisti(Object[] fotbalisti) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FISIER_FOTBALISTI))) {

            for (Object obiect : fotbalisti) {

                if (obiect instanceof Fotbalist) {

                    Fotbalist f = (Fotbalist) obiect;

                    writer.write(
                            f.getNume() + ";" +
                                    f.getPrenume() + ";" +
                                    f.getVarsta() + ";" +
                                    f.getGreutate() + ";" +
                                    f.getInaltime() + ";" +
                                    f.getEchipa() + ";" +
                                    f.getPost() + ";" +
                                    f.getNumarTricou() + ";" +
                                    f.getGoluri() + ";" +
                                    f.getMeciuriJucate()
                    );

                    writer.newLine();
                }
            }

            System.out.println("Fotbalistii au fost salvati!");

        } catch (IOException e) {
            System.out.println("Eroare la salvarea fotbalistilor: " + e.getMessage());
        }
    }

    // Citirea fotbalistilor din fisier
    public static Object[] citesteFotbalisti() {

        List<Fotbalist> lista = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FISIER_FOTBALISTI))) {

            String linie;

            while ((linie = reader.readLine()) != null) {

                String[] date = linie.split(";", -1);

                if (date.length == 10) {

                    try { // NOU: verificam conversia datelor

                        Fotbalist f = new Fotbalist(
                                date[0],
                                date[1],
                                Integer.parseInt(date[2]),
                                Double.parseDouble(date[3]),
                                Double.parseDouble(date[4]),
                                date[5],
                                date[6],
                                Integer.parseInt(date[7]),
                                Integer.parseInt(date[8]),
                                Integer.parseInt(date[9])
                        );

                        lista.add(f);

                    } catch (NumberFormatException e) {
                        System.out.println("Linie invalida in fisierul fotbalistilor: " + linie);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Eroare la citirea fotbalistilor: " + e.getMessage());
        }

        return lista.toArray(new Fotbalist[0]);
    }

    // Salvarea inotatorilor in fisier
    public static void salveazaInotatori(Object[] inotatori) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FISIER_INOTATORI))) {

            for (Object obiect : inotatori) {

                if (obiect instanceof Inotator) {

                    Inotator i = (Inotator) obiect;

                    writer.write(
                            i.getNume() + ";" +
                                    i.getPrenume() + ";" +
                                    i.getVarsta() + ";" +
                                    i.getGreutate() + ";" +
                                    i.getInaltime() + ";" +
                                    i.getStilPreferat() + ";" +
                                    i.getMedalii() + ";" +
                                    i.getTimpProba() + ";" +
                                    i.getCompetitii() + ";" +
                                    i.getClub()
                    );

                    writer.newLine();
                }
            }

            System.out.println("Inotatorii au fost salvati!");

        } catch (IOException e) {
            System.out.println("Eroare la salvarea inotatorilor: " + e.getMessage());
        }
    }

    // Citirea inotatorilor din fisier
    public static Object[] citesteInotatori() {

        List<Inotator> lista = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FISIER_INOTATORI))) {

            String linie;

            while ((linie = reader.readLine()) != null) {

                String[] date = linie.split(";", -1);

                if (date.length == 10) {

                    try { // NOU: verificam conversia datelor

                        Inotator i = new Inotator(
                                date[0],
                                date[1],
                                Integer.parseInt(date[2]),
                                Double.parseDouble(date[3]),
                                Double.parseDouble(date[4]),
                                date[5],
                                Integer.parseInt(date[6]),
                                Double.parseDouble(date[7]),
                                Integer.parseInt(date[8]),
                                date[9]
                        );

                        lista.add(i);

                    } catch (NumberFormatException e) {
                        System.out.println("Linie invalida in fisierul inotatorilor: " + linie);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Eroare la citirea inotatorilor: " + e.getMessage());
        }

        return lista.toArray(new Inotator[0]);
    }
}
