
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class InterfataGrafica extends JFrame {

    // Culori pentru design
    private final Color FUNDAL = new Color(15, 23, 42);
    private final Color CARD = new Color(30, 41, 59);
    private final Color ALBASTRU = new Color(59, 130, 246);
    private final Color VERDE = new Color(16, 185, 129);
    private final Color MOV = new Color(139, 92, 246);
    private final Color TEXT = new Color(241, 245, 249);
    private final Color TEXT_SECUNDAR = new Color(148, 163, 184);

    private Object[] fotbalisti;
    private Object[] inotatori;

    private JTextField goluriMinimeField;
    private JTextField varstaMaximaField;
    private JTextField medaliiMinimeField;
    private JTextField timpMaximField;

    // NOU: camp pentru cautarea dupa nume
    private JTextField cautareNumeField;

    private JTextArea rezultate;

    public InterfataGrafica(Object[] fotbalisti, Object[] inotatori) {
        this.fotbalisti = fotbalisti;
        this.inotatori = inotatori;

        setTitle("Sportivi - Administrare");
        setSize(950, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(FUNDAL);

        creareInterfata();

        setVisible(true);
    }

    private void creareInterfata() {
        setLayout(new BorderLayout(20, 20));

        JPanel principal = new JPanel(new BorderLayout(20, 20));
        principal.setBackground(FUNDAL);
        principal.setBorder(new EmptyBorder(25, 30, 25, 30));

        // ========== TITLU ==========
        JPanel antet = new JPanel(new BorderLayout());
        antet.setBackground(FUNDAL);

        JPanel titluri = new JPanel();
        titluri.setLayout(new BoxLayout(titluri, BoxLayout.Y_AXIS));
        titluri.setBackground(FUNDAL);

        JLabel titlu = new JLabel("SPORTIVI");
        titlu.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titlu.setForeground(TEXT);

        JLabel subtitlu = new JLabel(
                "Platforma de gestionare si cautare a sportivilor"
        );
        subtitlu.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitlu.setForeground(TEXT_SECUNDAR);

        titluri.add(titlu);
        titluri.add(Box.createVerticalStrut(5));
        titluri.add(subtitlu);

        JButton butonTotiSportivii =
                creareButon("Afiseaza toti sportivii", VERDE);

        butonTotiSportivii.addActionListener(
                e -> afiseazaTotiSportivii()
        );

        antet.add(titluri, BorderLayout.WEST);
        antet.add(butonTotiSportivii, BorderLayout.EAST);

        principal.add(antet, BorderLayout.NORTH);

        // ========== ZONA CENTRALA ==========
        JPanel centru = new JPanel(new BorderLayout(0, 20));
        centru.setBackground(FUNDAL);

        // NOU: CARD CAUTARE DUPA NUME
        JPanel cardNume = creareCard();

        JLabel titluNume = creareTitluCard("CAUTARE DUPA NUME");

        cautareNumeField = creareCamp();

        JButton butonCautareNume =
                creareButon("Cauta sportiv", MOV);

        butonCautareNume.setAlignmentX(Component.LEFT_ALIGNMENT);
        butonCautareNume.addActionListener(
                e -> cautaDupaNume()
        );

        // NOU: permite cautarea si prin apasarea tastei ENTER
        cautareNumeField.addActionListener(
                e -> cautaDupaNume()
        );

        cardNume.add(titluNume);
        cardNume.add(Box.createVerticalStrut(15));
        cardNume.add(creareEticheta("Introdu numele sau prenumele sportivului"));
        cardNume.add(cautareNumeField);
        cardNume.add(Box.createVerticalStrut(15));
        cardNume.add(butonCautareNume);

        centru.add(cardNume, BorderLayout.NORTH);

        // ========== CARDURI FOTBALISTI SI INOTATORI ==========
        JPanel carduri = new JPanel(new GridLayout(1, 2, 20, 0));
        carduri.setBackground(FUNDAL);

        carduri.add(creareCardFotbalisti());
        carduri.add(creareCardInotatori());

        centru.add(carduri, BorderLayout.CENTER);

        // ========== REZULTATE ==========
        JPanel panouRezultate = new JPanel(new BorderLayout(0, 10));
        panouRezultate.setBackground(FUNDAL);

        JLabel titluRezultate = new JLabel("REZULTATE");
        titluRezultate.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titluRezultate.setForeground(TEXT);

        rezultate = new JTextArea();
        rezultate.setEditable(false);
        rezultate.setLineWrap(true);
        rezultate.setWrapStyleWord(true);
        rezultate.setFont(new Font("Consolas", Font.PLAIN, 14));
        rezultate.setForeground(TEXT);
        rezultate.setBackground(new Color(17, 24, 39));
        rezultate.setCaretColor(TEXT);
        rezultate.setBorder(new EmptyBorder(15, 15, 15, 15));

        rezultate.setText(
                "Bine ai venit!\n\n" +
                        "Poti cauta sportivi dupa nume, dupa performanta " +
                        "sau poti afisa toti sportivii."
        );

        JScrollPane scroll = new JScrollPane(rezultate);
        scroll.setBorder(BorderFactory.createLineBorder(
                new Color(51, 65, 85), 1
        ));
        scroll.getViewport().setBackground(new Color(17, 24, 39));

        panouRezultate.add(titluRezultate, BorderLayout.NORTH);
        panouRezultate.add(scroll, BorderLayout.CENTER);

        centru.add(panouRezultate, BorderLayout.SOUTH);

        principal.add(centru, BorderLayout.CENTER);

        add(principal, BorderLayout.CENTER);
    }

    // ========== CARD FOTBALISTI ==========
    private JPanel creareCardFotbalisti() {
        JPanel card = creareCard();

        JLabel titlu = creareTitluCard("FOTBALISTI");

        goluriMinimeField = creareCamp();
        varstaMaximaField = creareCamp();

        card.add(titlu);
        card.add(Box.createVerticalStrut(15));

        card.add(creareEticheta("Numar minim de goluri"));
        card.add(goluriMinimeField);
        card.add(Box.createVerticalStrut(10));

        card.add(creareEticheta("Varsta maxima"));
        card.add(varstaMaximaField);
        card.add(Box.createVerticalStrut(15));

        JButton cautare = creareButon("Cauta fotbalisti", ALBASTRU);
        cautare.setAlignmentX(Component.LEFT_ALIGNMENT);
        cautare.addActionListener(e -> cautaFotbalisti());

        card.add(cautare);

        return card;
    }

    // ========== CARD INOTATORI ==========
    private JPanel creareCardInotatori() {
        JPanel card = creareCard();

        JLabel titlu = creareTitluCard("INOTATORI");

        medaliiMinimeField = creareCamp();
        timpMaximField = creareCamp();

        card.add(titlu);
        card.add(Box.createVerticalStrut(15));

        card.add(creareEticheta("Numar minim de medalii"));
        card.add(medaliiMinimeField);
        card.add(Box.createVerticalStrut(10));

        card.add(creareEticheta("Timp maxim (secunde)"));
        card.add(timpMaximField);
        card.add(Box.createVerticalStrut(15));

        JButton cautare = creareButon("Cauta inotatori", VERDE);
        cautare.setAlignmentX(Component.LEFT_ALIGNMENT);
        cautare.addActionListener(e -> cautaInotatori());

        card.add(cautare);

        return card;
    }

    // ========== DESIGN CARD ==========
    private JPanel creareCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        return card;
    }

    private JLabel creareTitluCard(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 19));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel creareEticheta(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(TEXT_SECUNDAR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField creareCamp() {
        JTextField camp = new JTextField();
        camp.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        camp.setForeground(TEXT);
        camp.setBackground(new Color(15, 23, 42));
        camp.setCaretColor(TEXT);

        camp.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(71, 85, 105), 1
                ),
                new EmptyBorder(8, 10, 8, 10)
        ));

        camp.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        camp.setAlignmentX(Component.LEFT_ALIGNMENT);

        return camp;
    }

    private JButton creareButon(String text, Color culoare) {
        JButton buton = new JButton(text);
        buton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        buton.setForeground(Color.WHITE);
        buton.setBackground(culoare);
        buton.setFocusPainted(false);
        buton.setBorder(new EmptyBorder(11, 18, 11, 18));
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return buton;
    }

    // ========== CAUTARE DUPA NUME ==========
    // NOU: cauta atat fotbalisti, cat si inotatori
    private void cautaDupaNume() {

        String numeCautat = cautareNumeField.getText()
                .trim()
                .toLowerCase();

        if (numeCautat.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Introdu un nume sau un prenume!",
                    "Atentie",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        StringBuilder rezultat = new StringBuilder();

        int numarGasiti = 0;

        rezultat.append("========== REZULTATE CAUTARE ==========\n\n");

        // Cautare in vectorul de fotbalisti
        for (Object obiect : fotbalisti) {

            if (obiect instanceof Fotbalist) {

                Fotbalist f = (Fotbalist) obiect;

                String numeComplet = (
                        f.getNume() + " " + f.getPrenume()
                ).toLowerCase();

                if (numeComplet.contains(numeCautat)) {

                    rezultat.append("FOTBALIST:\n");
                    rezultat.append(f.toString());
                    rezultat.append("\n\n");

                    numarGasiti++;
                }
            }
        }

        // Cautare in vectorul de inotatori
        for (Object obiect : inotatori) {

            if (obiect instanceof Inotator) {

                Inotator i = (Inotator) obiect;

                String numeComplet = (
                        i.getNume() + " " + i.getPrenume()
                ).toLowerCase();

                if (numeComplet.contains(numeCautat)) {

                    rezultat.append("INOTATOR:\n");
                    rezultat.append(i.toString());
                    rezultat.append("\n\n");

                    numarGasiti++;
                }
            }
        }

        if (numarGasiti == 0) {
            rezultat.append(
                    "Nu a fost gasit niciun sportiv cu numele: "
            );
            rezultat.append(numeCautat);
        } else {
            rezultat.insert(
                    0,
                    "Au fost gasiti " + numarGasiti +
                            " sportiv(i).\n\n"
            );
        }

        rezultate.setText(rezultat.toString());
        rezultate.setCaretPosition(0);
    }

    // ========== CAUTARE FOTBALISTI ==========
    private void cautaFotbalisti() {
        try {
            int goluri = Integer.parseInt(
                    goluriMinimeField.getText().trim()
            );

            int varsta = Integer.parseInt(
                    varstaMaximaField.getText().trim()
            );

            if (goluri < 0 || varsta < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Valorile nu pot fi negative!",
                        "Date invalide",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            String rezultat = Main.cautaFotbalisti(
                    fotbalisti, goluri, varsta
            );

            rezultate.setText(rezultat);
            rezultate.setCaretPosition(0);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Introdu valori numerice valide!",
                    "Eroare",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ========== CAUTARE INOTATORI ==========
    private void cautaInotatori() {
        try {
            int medalii = Integer.parseInt(
                    medaliiMinimeField.getText().trim()
            );

            double timp = Double.parseDouble(
                    timpMaximField.getText().trim().replace(',', '.')
            );

            if (medalii < 0 || timp < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Valorile nu pot fi negative!",
                        "Date invalide",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            String rezultat = Main.cautaInotatori(
                    inotatori, medalii, timp
            );

            rezultate.setText(rezultat);
            rezultate.setCaretPosition(0);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Introdu valori numerice valide!",
                    "Eroare",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ========== AFISARE TOTI SPORTIVII ==========
    private void afiseazaTotiSportivii() {

        StringBuilder rezultat = new StringBuilder();

        rezultat.append("========== FOTBALISTI ==========\n\n");

        for (Object obiect : fotbalisti) {
            if (obiect instanceof Fotbalist) {
                Fotbalist f = (Fotbalist) obiect;
                rezultat.append(f.toString()).append("\n\n");
            }
        }

        rezultat.append("\n========== INOTATORI ==========\n\n");

        for (Object obiect : inotatori) {
            if (obiect instanceof Inotator) {
                Inotator i = (Inotator) obiect;
                rezultat.append(i.toString()).append("\n\n");
            }
        }

        rezultate.setText(rezultat.toString());
        rezultate.setCaretPosition(0);
    }
}
