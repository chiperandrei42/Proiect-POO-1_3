import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void filtreazaChitare(ArrayList<Object> vector, double pretMaxim, int numarCorzi){
        boolean gasit=false;
        for (Object obj : vector){
            if (obj instanceof Chitara){
                Chitara c = (Chitara) obj;
                if (c.getPret() <= pretMaxim && c.getNumarCorzi() == numarCorzi){
                    System.out.println(c);
                    gasit=true;
                }
            }
        }
        if (!gasit){
            System.out.println("Nicio chitara nu satisface conditiile");
        }
    }

    public static void filtreazaPiane(ArrayList<Object> vector, double pretMaxim, String tipPian) {
        boolean gasit = false;
        for (Object obj : vector) {
            if (obj instanceof Pian) {
                Pian p = (Pian) obj;
                if (p.getPret() <= pretMaxim && p.getTipPian().equalsIgnoreCase(tipPian)) {
                    System.out.println(p);
                    gasit = true;
                }
            }
        }
        if (!gasit) {
            System.out.println("Niciun pian nu satisface ambele conditii.");
        }
    }

    public static void main (String[] args){
        System.out.println("================ 1. TESTARE CHITARA ================");
        Chitara c1 = new Chitara();
        System.out.println("Chitara default:\n" + c1);
        Chitara c2 = new Chitara("Stratocaster", 4200.0, "Fender", 3.6, false,
                6, "Artar", true, 648.0, "Sunburst");
        System.out.println("\nChitara completa:\n" + c2);
        Chitara c3 = new Chitara(c2);
        c3.setPret(3950.0);
        System.out.println("\nCopie chitara modificata (Pret nou: " + c3.getPret() + "):\n" + c3);
        c2.canta();
        c2.acordeaza();

        System.out.println("\n================ 2. TESTARE PIAN ================");
        Pian p1 = new Pian();
        System.out.println("Pian default:\n" + p1);
        Pian p2 = new Pian("U1", 28000.0, "Yamaha", 228.0, true,
                88, 3, "Vertical", true, 256);
        System.out.println("\nPian complet:\n" + p2);
        Pian p3 = new Pian(p2);
        p3.setPret(27000.0);
        System.out.println("\nCopie pian modificata (Pret nou: " + p3.getPret() + "):\n" + p3);
        p2.canta();
        p2.acordeaza();

        ArrayList<Object> vInstrumente = new ArrayList<>();
        ArrayList<Object> vChitare = new ArrayList<>();
        ArrayList<Object> vPiane = new ArrayList<>();

        for (int i = 1; i <= 10; i++){
            vInstrumente.add(new InstrumentMuzical("Instrument_" + i, 500.0 + i * 100, "Brand", 2.0, true));
            vChitare.add(new Chitara("Chitara_" + i, 1200.0 + i * 100, "Fender", 3.0, false, 6, "Artar", true, 648.0, "Negru"));
            vPiane.add(new Pian("Pian_" + i, 15000.0 + i * 500, "Yamaha", 200.0, true, 88, 3, "Vertical", true, 256));
        }

        System.out.println("\n================ 3. AFISARE VECTORI (cate 10 elemente) ================");
        for (int i = 1; i <= 10; i++){
            while(i>=4){
                if(500.0+i*100>2000.0){
                    System.out.println(vChitare);
                }
            }
        }
        for (Object obj : vInstrumente) System.out.println(obj);
        for (Object obj : vChitare)     System.out.println(obj);
        for (Object obj : vPiane)       System.out.println(obj);

        Scanner sc = new Scanner(System.in);

        System.out.println("\n================ 4. FILTRARE CHITARE ================");
        System.out.print("Introduceti pretul maxim pentru chitara (ex: 1800): ");
        double pretMaxChitara = sc.nextDouble();
        System.out.print("Introduceti numarul de corzi (6 sau 7): ");
        int corziCautate = sc.nextInt();
        filtreazaChitare(vChitare, pretMaxChitara, corziCautate);

        System.out.println("\n================ 5. FILTRARE PIANE ================");
        System.out.print("Introduceti pretul maxim pentru pian (ex: 18000): ");
        double pretMaxPian = sc.nextDouble();
        System.out.print("Introduceti tipul pianului (Vertical sau Digital): ");
        String tipCautat = sc.next();
        filtreazaPiane(vPiane, pretMaxPian, tipCautat);

        sc.close();

    }
}