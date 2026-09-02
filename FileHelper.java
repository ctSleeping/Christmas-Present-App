import java.io.*;
import java.util.*;

public class FileHelper {

    public static ArrayList<Lahja> lataa() {
        ArrayList<Lahja> lista = new ArrayList<>();

        File tiedosto = new File("lahjalista.txt");

        if (!tiedosto.exists()) {
            return lista;
        }

        try {
            Scanner lukija = new Scanner(tiedosto);

            while (lukija.hasNextLine()) {
                String rivi = lukija.nextLine();
                String[] osat = rivi.split(",");

                String tuote = osat[0];
                String saaja = osat[1];
                double hinta = Double.parseDouble(osat[2]);

                Lahja lahja = new Lahja(tuote, saaja, hinta);
                lista.add(lahja);
            }
            lukija.close();
        } catch (Exception e) {
            System.out.println("Virhe latauksessa: " + e.getMessage());
        }
        return lista;
    }
    public static void tallenna(ArrayList<Lahja> lista) {
        // Lahjalistan tallennus tiedostoon
        try {
            PrintWriter kirjoittaja = new PrintWriter(new FileWriter("lahjalista.txt"));
            for (Lahja l : lista) {
                kirjoittaja.println(l.getTuote() + "," + l.getSaaja() + "," + l.getHinta());
            }
            kirjoittaja.close();
        } catch (Exception e) {
            System.out.println("Virhe tallennuksessa: " + e.getMessage());
        }
    }
}