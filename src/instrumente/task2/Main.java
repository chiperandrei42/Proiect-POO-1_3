package instrumente.task2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Constructor fără argumente
        Vioara vioaraImplicita = new Vioara();
        Tobe tobeImplicite = new Tobe();

        // Constructor cu toate argumentele
        Vioara vioara = new Vioara(
                "Stradivarius Model", "Stentor", 1800.0, 2023, "Maro lucios", "Nou",
                "4/4", "Molid și arțar", 4, true, "Ulei"
        );
        Tobe tobe = new Tobe(
                "Export Series", "Pearl", 4200.0, 2022, "Negru", "Nou",
                5, true, "Acustice", "Mylar", true
        );

        // Constructor de copiere + modificare prin setteri
        Vioara copieVioara = new Vioara(vioara);
        copieVioara.setPret(1650.0);
        copieVioara.setStare("Resigilat");

        Tobe copieTobe = new Tobe(tobe);
        copieTobe.setNumarTobe(6);

        System.out.println("=== Afișare caracteristici (toString) ===");
        System.out.println(vioaraImplicita);
        System.out.println(vioara);
        System.out.println("Copie modificată: " + copieVioara);
        System.out.println();
        System.out.println(tobeImplicite);
        System.out.println(tobe);
        System.out.println("Copie modificată: " + copieTobe);

        System.out.println("\n=== Metode din interfață ===");
        vioara.acordeaza();
        vioara.canta();
        tobe.acordeaza();
        tobe.canta();

        // Punctul 3: Câte un vector cu 10 elemente din fiecare clasă (ArrayList<Object>)
        ArrayList<Object> viori = new ArrayList<>();
        viori.add(new Vioara("Student I", "Stentor", 750.0, 2022, "Maro", "Nou", "4/4", "Molid", 4, true, "Nitro"));
        viori.add(new Vioara("Student II", "Stentor", 1100.0, 2023, "Chihlimbar", "Nou", "3/4", "Molid și arțar", 4, true, "Ulei"));
        viori.add(new Vioara("V5SC", "Yamaha", 2100.0, 2024, "Natur", "Nou", "4/4", "Arțar european", 4, true, "Ulei"));
        viori.add(new Vioara("V7SG", "Yamaha", 3400.0, 2023, "Maro închis", "Nou", "4/4", "Molid și arțar", 4, true, "Ulei"));
        viori.add(new Vioara("A-100", "Hora Reghin", 650.0, 2021, "Natur", "Folosit", "1/2", "Molid", 4, true, "Nitro"));
        viori.add(new Vioara("Maestro", "Hora Reghin", 2600.0, 2022, "Roșcat", "Nou", "4/4", "Molid de rezonanță", 4, false, "Ulei"));
        viori.add(new Vioara("SV-175", "Cremona", 1450.0, 2020, "Antic", "Folosit", "4/4", "Molid și arțar", 4, true, "Ulei"));
        viori.add(new Vioara("YEV-104", "Yamaha", 3900.0, 2024, "Negru", "Nou", "4/4", "Nuc și arțar", 4, false, "Mat"));
        viori.add(new Vioara("NS Design WAV4", "NS Design", 4800.0, 2023, "Roșu", "Nou", "4/4", "Arțar", 4, false, "Lucios"));
        viori.add(new Vioara("Cantabile V-200", "Gliga", 3100.0, 2022, "Auriu", "Resigilat", "4/4", "Molid și arțar", 4, true, "Ulei"));

        ArrayList<Object> seturiTobe = new ArrayList<>();
        seturiTobe.add(new Tobe("Export EXX", "Pearl", 4200.0, 2022, "Negru", "Nou", 5, true, "Acustice", "Mylar", true));
        seturiTobe.add(new Tobe("Imperialstar", "Tama", 3800.0, 2023, "Albastru", "Nou", 5, true, "Acustice", "Remo", true));
        seturiTobe.add(new Tobe("Rydeen", "Yamaha", 3200.0, 2021, "Roșu", "Folosit", 5, true, "Acustice", "Mylar", false));
        seturiTobe.add(new Tobe("TD-07DMK", "Roland", 4500.0, 2024, "Negru", "Nou", 5, true, "Electronice", "Mesh", false));
        seturiTobe.add(new Tobe("TD-17KVX", "Roland", 8900.0, 2024, "Negru", "Nou", 5, true, "Electronice", "Mesh", false));
        seturiTobe.add(new Tobe("Nitro Max", "Alesis", 2400.0, 2023, "Negru-Roșu", "Nou", 5, true, "Electronice", "Mesh", true));
        seturiTobe.add(new Tobe("Roadshow", "Pearl", 2900.0, 2020, "Gri", "Folosit", 5, true, "Acustice", "Mylar", true));
        seturiTobe.add(new Tobe("AQ2 Stage", "Sonor", 6500.0, 2023, "Natur", "Nou", 5, false, "Acustice", "Remo", false));
        seturiTobe.add(new Tobe("Catalina Club", "Gretsch", 5400.0, 2022, "Alb perlat", "Resigilat", 4, false, "Acustice", "Evans", false));
        seturiTobe.add(new Tobe("DM-210", "NUX", 1950.0, 2023, "Negru", "Nou", 5, true, "Electronice", "Mesh", true));

        System.out.println("\n=== Lista de viori (" + viori.size() + " elemente) ===");
        for (int i = 0; i < viori.size(); i++) {
            System.out.println((i + 1) + ". " + viori.get(i));
        }

        System.out.println("\n=== Lista de tobe (" + seturiTobe.size() + " elemente) ===");
        for (int i = 0; i < seturiTobe.size(); i++) {
            System.out.println((i + 1) + ". " + seturiTobe.get(i));
        }

        // Punctul 4: Filtrare după două condiții introduse de utilizator
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== Filtrare viori ===");
        System.out.print("Introduceți prețul maxim (lei): ");
        double pretMaxVioara = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Introduceți mărimea dorită (ex: 4/4, 3/4, 1/2): ");
        String marimeVioara = scanner.nextLine().trim();
        afiseazaVioriFiltrate(viori, pretMaxVioara, marimeVioara);

        System.out.println("\n=== Filtrare tobe ===");
        System.out.print("Introduceți prețul maxim (lei): ");
        double pretMaxTobe = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Introduceți tipul dorit (ex: Acustice, Electronice): ");
        String tipTobe = scanner.nextLine().trim();
        afiseazaTobeFiltrate(seturiTobe, pretMaxTobe, tipTobe);

        scanner.close();
    }

    public static void afiseazaVioriFiltrate(ArrayList<Object> viori, double pretMaxim, String marimeCautata) {
        System.out.println("Viori cu preț <= " + pretMaxim + " și mărime \"" + marimeCautata + "\":");
        boolean gasit = false;
        for (Object obj : viori) {
            if (obj instanceof Vioara) {
                Vioara v = (Vioara) obj;
                if (v.getPret() <= pretMaxim && v.getMarime().equalsIgnoreCase(marimeCautata)) {
                    System.out.println("- " + v);
                    gasit = true;
                }
            }
        }
        if (!gasit) {
            System.out.println("Nicio vioară nu satisface ambele condiții.");
        }
    }

    public static void afiseazaTobeFiltrate(ArrayList<Object> seturiTobe, double pretMaxim, String tipTobeCautat) {
        System.out.println("Seturi de tobe cu preț <= " + pretMaxim + " și tip \"" + tipTobeCautat + "\":");
        boolean gasit = false;
        for (Object obj : seturiTobe) {
            if (obj instanceof Tobe) {
                Tobe t = (Tobe) obj;
                if (t.getPret() <= pretMaxim && t.getTipTobe().equalsIgnoreCase(tipTobeCautat)) {
                    System.out.println("- " + t);
                    gasit = true;
                }
            }
        }
        if (!gasit) {
            System.out.println("Niciun set de tobe nu satisface ambele condiții.");
        }
    }
}
