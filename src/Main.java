import java.util.ArrayList;

public class Main {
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
        for (Object obj : vInstrumente) System.out.println(obj);
        for (Object obj : vChitare)     System.out.println(obj);
        for (Object obj : vPiane)       System.out.println(obj);

    }
}