import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Front {
    public static void main(String[] args) {
        ArrayList<Lahja> lista = FileHelper.lataa();

        // Pääikkunan luonti
        JFrame ikkuna = new JFrame("Lahjalista-app");
        ikkuna.setSize(500, 500);
        ikkuna.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ikkuna.setLayout(new BorderLayout());

        // Lahjan lisäyspaneeli
        JPanel lahjaPaneeli = new JPanel(new GridLayout(4, 2, 10, 10));
        lahjaPaneeli.setBorder(BorderFactory.createTitledBorder("Lisää lahja"));

        // Lahjan lisäyspaneelin komponentit/sivutekstit
        JLabel tuoteLabel = new JLabel("Tuotteen nimi:");
        JLabel saajaLabel = new JLabel("Saaja:");
        JLabel hintaLabel = new JLabel("Hinta:");

        // Tekstikentät lahjan tiedoille
        JTextField tuoteKentta = new JTextField();
        JTextField saajaKentta = new JTextField();
        JTextField hintaKentta = new JTextField();

        JButton lisaaNappi = new JButton("Lisää lahja");

        // Lahjan lisäyspaneelin komponenttien järjestely
        lahjaPaneeli.add(tuoteLabel);
        lahjaPaneeli.add(tuoteKentta);
        lahjaPaneeli.add(saajaLabel);
        lahjaPaneeli.add(saajaKentta);
        lahjaPaneeli.add(hintaLabel);
        lahjaPaneeli.add(hintaKentta);
        lahjaPaneeli.add(new JLabel());
        lahjaPaneeli.add(lisaaNappi);

        // Listan näyttöalue
        JTextArea listaAlue = new JTextArea();
        listaAlue.setEditable(false);
        JScrollPane scroll = new JScrollPane(listaAlue);
        scroll.setBorder(BorderFactory.createTitledBorder("Lahjalista"));

        // Kokonaisrahasumman näyttöalue
        JLabel summaLabel = new JLabel();
        summaLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //Rahasumman träkkäys ja näkymän päivitys
        Runnable paivitaNakyma = () -> {
        listaAlue.setText("");
        double summa = 0;

        // Lahjalistan päivitys ja rahasumman laskenta
        int i = 1;
        for (Lahja l : lista) {
            listaAlue.append(i + ". " + l.getTuote() + " (" + l.getSaaja() + ") - " + l.getHinta() + " €\n");
            summa += l.getHinta();
            i++;
            }
            summaLabel.setText("Kokonaisrahamäärä: " + summa + " €");
        };
        paivitaNakyma.run();

        // Lahjan lisäysnapin toiminnallisuus
        lisaaNappi.addActionListener(e -> {
            if (tuoteKentta.getText().isEmpty() || saajaKentta.getText().isEmpty() || hintaKentta.getText().isEmpty()) {
                JOptionPane.showMessageDialog(ikkuna,"Puuttelliset tiedot!");
                return;
            }
            try {
                double hinta = Double.parseDouble(hintaKentta.getText());

                //Olion luonti ja tallennus
                Lahja uusi = new Lahja( tuoteKentta.getText(),saajaKentta.getText(),hinta);

                lista.add(uusi);
                FileHelper.tallenna(lista);

                tuoteKentta.setText("");
                saajaKentta.setText("");
                hintaKentta.setText("");
            
                paivitaNakyma.run();

                //Varmistetaan että hinta on numero, muuten näytetään virheilmoitus 
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(ikkuna, "Hinta täytyy olla numero!");
            }
        });
        ikkuna.add(lahjaPaneeli, BorderLayout.NORTH);
        ikkuna.add(scroll, BorderLayout.CENTER);
        ikkuna.add(summaLabel, BorderLayout.SOUTH);
        ikkuna.setVisible(true);
    }
}