import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
public class InterfataGrafica extends JFrame {
    private ArrayList<Object> vChitara;
    private ArrayList<Object> vPiane;

    private JTextField txtPretChitara;
    private JTextField txtCorzi;

    private JTextField txtPretPian;
    private JTextField txtTipPian;

    private JTextArea zonaAfisare;

    public InterfataGrafica(ArrayList<Object> vChitara, ArrayList<Object> vPiane){
        this.vChitara=vChitara;
        this.vPiane=vPiane;

        setTitle("Filtrare Intrumente Muzicale");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panouSus = new JPanel(new GridLayout(2, 1, 5, 5));
        JPanel panouChitare = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panouChitare.setBorder(BorderFactory.createTitledBorder("Filtreaza Chitare"));

        txtPretChitara = new JTextField("1800", 8);
        txtCorzi = new JTextField("6", 5);
        JButton btnFiltreazaChitare = new JButton("Filtreaza Chitare");

        panouChitare.add(new JLabel("Pret maxim:"));
        panouChitare.add(txtPretChitara);
        panouChitare.add(new JButton("Numar corzi (6 sau 7):"));
        panouChitare.add(txtCorzi);
        panouChitare.add(btnFiltreazaChitare);

        JPanel panouPiane = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panouPiane.setBorder(BorderFactory.createTitledBorder("Filtrare Piane"));

        txtPretPian = new JTextField("18000", 8);
        txtTipPian = new JTextField("Vertical",10);
        JButton btnFiltreazaPiane = new JButton("Filtreaza Piane");

        panouPiane.add(new JLabel("PretMaxim:"));
        panouPiane.add(txtPretPian);
        panouPiane.add(new JLabel("Tip pian (Vertical / Digital)"));
        panouPiane.add(txtTipPian);
        panouPiane.add(btnFiltreazaPiane);

        panouSus.add(panouChitare);
        panouSus.add(panouPiane);
        add(panouSus, BorderLayout.NORTH);

        zonaAfisare = new JTextArea();
        zonaAfisare.setEditable(false);
        zonaAfisare.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(zonaAfisare), BorderLayout.CENTER);

        JPanel panouJos = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnToate = new JButton("Afiseaza toate elementele");
        JButton btnCurata = new JButton("Curata");
        panouJos.add(btnToate);
        panouJos.add(btnCurata);
        add(panouJos, BorderLayout.SOUTH);

        btnFiltreazaChitare.addActionListener(e -> filtreazaChitare());
        btnFiltreazaPiane.addActionListener(e -> filtreazaPiane());
        btnToate.addActionListener(e -> afiseazaToate());
        btnCurata.addActionListener(e -> zonaAfisare.setText(""));

        setVisible(true);

    }
    private void filtreazaChitare() {
        try {
            double pretMaxim = Double.parseDouble(txtPretChitara.getText().trim());
            int numarCorzi = Integer.parseInt(txtCorzi.getText().trim());

            StringBuilder sb = new StringBuilder();
            sb.append("=== CHITARE CU PRET <= ").append(pretMaxim)
                    .append(" SI CORZI == ").append(numarCorzi).append(" ===\n\n");

            boolean gasit = false;
            for (Object obj : vChitara) {
                if (obj instanceof Chitara) {
                    Chitara c = (Chitara) obj;
                    if (c.getPret() <= pretMaxim && c.getNumarCorzi() == numarCorzi) {
                        sb.append(c).append("\n");
                        gasit = true;
                    }
                }
            }

            if (!gasit) {
                sb.append("Nicio chitara nu satisface ambele conditii.");
            }

            zonaAfisare.setText(sb.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Introduceti numere valide pentru pret si numarul de corzi!");
        }
    }

    private void filtreazaPiane() {
        try {
            double pretMaxim = Double.parseDouble(txtPretPian.getText().trim());
            String tipPian = txtTipPian.getText().trim();

            StringBuilder sb = new StringBuilder();
            sb.append("=== PIANE CU PRET <= ").append(pretMaxim)
                    .append(" SI TIP == ").append(tipPian).append(" ===\n\n");

            boolean gasit = false;
            for (Object obj : vPiane) {
                if (obj instanceof Pian) {
                    Pian p = (Pian) obj;
                    if (p.getPret() <= pretMaxim && p.getTipPian().equalsIgnoreCase(tipPian)) {
                        sb.append(p).append("\n");
                        gasit = true;
                    }
                }
            }

            if (!gasit) {
                sb.append("Niciun pian nu satisface ambele conditii.");
            }

            zonaAfisare.setText(sb.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Introduceti un numar valid pentru pret!");
        }
    }

    private void afiseazaToate() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== TOATE CHITARELE ===\n");
        for (Object obj : vChitara) {
            sb.append(obj).append("\n");
        }
        sb.append("\n=== TOATE PIANELE ===\n");
        for (Object obj : vPiane) {
            sb.append(obj).append("\n");
        }
        zonaAfisare.setText(sb.toString());
    }

    public static void main(String[] args) {
        ArrayList<Object> vChitara = new ArrayList<>();
        ArrayList<Object> vPiane = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            vChitara.add(new Chitara("Chitara_" + i, 1200.0 + i * 100, "Fender", 3.0, false,
                    (i % 2 == 0 ? 6 : 7), "Artar", true, 648.0, "Negru"));
            vPiane.add(new Pian("Pian_" + i, 15000.0 + i * 500, "Yamaha", 200.0, true,
                    88, 3, (i % 2 == 0 ? "Vertical" : "Digital"), true, 256));
        }

        new InterfataGrafica(vChitara, vPiane);
    }
}

