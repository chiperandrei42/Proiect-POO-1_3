import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class Main {

    public static String filtrareDupaPret(ArrayList<Object> instrumente, double pretMinim) {

        String rezultat = "";

        for (int i = 0; i < instrumente.size(); i++) {

            Object obiect = instrumente.get(i);

            if (obiect instanceof InstrumentMuzical) {

                InstrumentMuzical instrument = (InstrumentMuzical) obiect;

                if (instrument.getPret() >= pretMinim) {
                    rezultat += instrument.toString() + "\n\n";
                }
            }
        }

        if (rezultat.equals("")) {
            rezultat = "Nu exista instrumente la acest pret.";
        }

        return rezultat;
    }


    public static String filtrareDupaBrand(ArrayList<Object> instrumente, String brand) {

        String rezultat = "";

        for (int i = 0; i < instrumente.size(); i++) {

            Object obiect = instrumente.get(i);

            if (obiect instanceof InstrumentMuzical) {

                InstrumentMuzical instrument = (InstrumentMuzical) obiect;

                if (instrument.getBrand().equalsIgnoreCase(brand)) {
                    rezultat += instrument.toString() + "\n\n";
                }
            }
        }

        if (rezultat.equals("")) {
            rezultat = "Nu exista instrumente cu acest brand.";
        }

        return rezultat;
    }


    public static void main(String[] args) {

        ArrayList<Object> instrumente = new ArrayList<>();

        instrumente.add(new InstrumentMuzical());
        instrumente.add(new InstrumentMuzical("Saxofon Alto", 4500.0, "Yamaha", 3.2, false));
        instrumente.add(new InstrumentMuzical("Saxofon Tenor", 5500.0, "Selmer", 3.8, false));
        instrumente.add(new InstrumentMuzical("Saxofon Soprano", 4000.0, "Jupiter", 3.0, false));
        instrumente.add(new InstrumentMuzical("Saxofon Bariton", 7500.0, "Yamaha", 6.5, false));
        instrumente.add(new InstrumentMuzical("Contrabas Master", 3800.0, "Hora", 11.0, true));
        instrumente.add(new InstrumentMuzical("Contrabas Classic", 4200.0, "Hora", 12.0, true));
        instrumente.add(new InstrumentMuzical("Contrabas Student", 2500.0, "Stentor", 10.0, true));
        instrumente.add(new InstrumentMuzical("Contrabas Concert", 7000.0, "Yamaha", 12.0, true));
        instrumente.add(new InstrumentMuzical("Contrabas Junior", 2000.0, "Stentor", 9.0, true));


        ArrayList<Object> saxofon = new ArrayList<>();

        saxofon.add(new Saxofon());
        saxofon.add(new Saxofon("YAS-280", 4500.0, "Yamaha", 3.2, false, "Alto", "Alama", 23, true, "Auriu"));
        saxofon.add(new Saxofon("YAS-480", 6000.0, "Yamaha", 3.5, false, "Alto", "Alama", 23, true, "Auriu"));
        saxofon.add(new Saxofon("YTS-280", 5500.0, "Yamaha", 3.8, false, "Tenor", "Alama", 23, true, "Auriu"));
        saxofon.add(new Saxofon("YTS-480", 7000.0, "Yamaha", 4.0, false, "Tenor", "Alama", 23, true, "Auriu"));
        saxofon.add(new Saxofon("JAS-500", 3500.0, "Jupiter", 3.2, false, "Alto", "Alama", 23, true, "Auriu"));
        saxofon.add(new Saxofon("SAS-100", 4000.0, "Selmer", 3.4, false, "Soprano", "Alama", 22, true, "Argintiu"));
        saxofon.add(new Saxofon("AS-710", 3200.0, "Antigua", 3.3, false, "Alto", "Alama", 23, true, "Auriu"));
        saxofon.add(new Saxofon("TS-200", 4800.0, "Conn", 3.9, false, "Tenor", "Alama", 23, true, "Auriu"));
        saxofon.add(new Saxofon("A-500", 5200.0, "Yanagisawa", 3.5, false, "Alto", "Alama", 23, true, "Auriu"));


        ArrayList<Object> contrabas = new ArrayList<>();

        contrabas.add(new Contrabas());
        contrabas.add(new Contrabas("Master", 3800.0, "Hora", 11.0, true, 4, "Molid", true, 1.85, "3/4"));
        contrabas.add(new Contrabas("Classic", 4200.0, "Hora", 12.0, true, 4, "Arțar", true, 1.90, "4/4"));
        contrabas.add(new Contrabas("Student", 2500.0, "Stentor", 10.0, true, 4, "Molid", true, 1.75, "1/2"));
        contrabas.add(new Contrabas("Academy", 5000.0, "Yamaha", 11.0, true, 4, "Arțar", true, 1.85, "3/4"));
        contrabas.add(new Contrabas("Bass 100", 3200.0, "Cremona", 10.0, true, 4, "Molid", true, 1.80, "3/4"));
        contrabas.add(new Contrabas("Orchestra", 6500.0, "Stentor", 12.0, true, 5, "Arțar", true, 1.90, "4/4"));
        contrabas.add(new Contrabas("Classic Pro", 5500.0, "Hora", 11.0, true, 4, "Molid", false, 1.85, "3/4"));
        contrabas.add(new Contrabas("Concert", 7000.0, "Yamaha", 12.0, true, 4, "Arțar", true, 1.90, "4/4"));
        contrabas.add(new Contrabas("Junior", 2000.0, "Stentor", 9.0, true, 4, "Molid", true, 1.60, "1/4"));


        System.out.println("\n=== Instrumente muzicale ===");

        for (int i = 0; i < instrumente.size(); i++) {
            System.out.println(instrumente.get(i));
        }

        System.out.println("\n=== Saxofoane ===");

        for (int i = 0; i < saxofon.size(); i++) {
            System.out.println(saxofon.get(i));
        }

        System.out.println("\n=== Contrabasuri ===");

        for (int i = 0; i < contrabas.size(); i++) {
            System.out.println(contrabas.get(i));
        }


        SwingUtilities.invokeLater(() -> {
            new InterfataGrafica(instrumente);
        });
    }
}