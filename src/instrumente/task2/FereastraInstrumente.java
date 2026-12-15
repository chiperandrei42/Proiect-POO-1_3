package instrumente.task2;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FereastraInstrumente extends JFrame {
    private final ArrayList<Object> viori;
    private final ArrayList<Object> seturiTobe;

    private final JTextField txtPretMaxVioara = new JTextField(10);
    private final JTextField txtMarimeVioara = new JTextField(10);
    private final JTextArea areaRezultateViori = new JTextArea(14, 60);

    private final JTextField txtPretMaxTobe = new JTextField(10);
    private final JTextField txtTipTobe = new JTextField(10);
    private final JTextArea areaRezultateTobe = new JTextArea(14, 60);

    public FereastraInstrumente(ArrayList<Object> viori, ArrayList<Object> seturiTobe) {
        this.viori = viori;
        this.seturiTobe = seturiTobe;

        setTitle("Catalog Instrumente Muzicale - Vioară & Tobe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 480);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Viori", creeazaPanouViori());
        tabs.addTab("Tobe", creeazaPanouTobe());

        add(tabs);
        afiseazaToateViorile();
        afiseazaToateTobele();
    }

    private JPanel creeazaPanouViori() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controale = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        controale.add(new JLabel("Preț maxim (lei):"));
        controale.add(txtPretMaxVioara);
        controale.add(new JLabel("Mărime (ex: 4/4, 3/4, 1/2):"));
        controale.add(txtMarimeVioara);

        JButton btnFiltreaza = new JButton("Filtrează");
        JButton btnToate = new JButton("Afișează toate");
        controale.add(btnFiltreaza);
        controale.add(btnToate);

        areaRezultateViori.setEditable(false);
        areaRezultateViori.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        btnFiltreaza.addActionListener(e -> filtreazaViori());
        btnToate.addActionListener(e -> afiseazaToateViorile());

        panel.add(controale, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaRezultateViori), BorderLayout.CENTER);
        return panel;
    }

    private JPanel creeazaPanouTobe() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controale = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        controale.add(new JLabel("Preț maxim (lei):"));
        controale.add(txtPretMaxTobe);
        controale.add(new JLabel("Tip (Acustice / Electronice):"));
        controale.add(txtTipTobe);

        JButton btnFiltreaza = new JButton("Filtrează");
        JButton btnToate = new JButton("Afișează toate");
        controale.add(btnFiltreaza);
        controale.add(btnToate);

        areaRezultateTobe.setEditable(false);
        areaRezultateTobe.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        btnFiltreaza.addActionListener(e -> filtreazaTobe());
        btnToate.addActionListener(e -> afiseazaToateTobele());

        panel.add(controale, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaRezultateTobe), BorderLayout.CENTER);
        return panel;
    }

    private void filtreazaViori() {
        double pretMaxim;
        try {
            pretMaxim = Double.parseDouble(txtPretMaxVioara.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Introduceți un preț maxim valid (număr).",
                    "Eroare", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String marimeCautata = txtMarimeVioara.getText().trim();
        if (marimeCautata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Introduceți mărimea dorită (ex: 4/4).",
                    "Eroare", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Viori cu preț <= ").append(pretMaxim)
          .append(" și mărime \"").append(marimeCautata).append("\":\n\n");

        int gasite = 0;
        for (Object obj : viori) {
            if (obj instanceof Vioara) {
                Vioara v = (Vioara) obj;
                if (v.getPret() <= pretMaxim && v.getMarime().equalsIgnoreCase(marimeCautata)) {
                    sb.append(++gasite).append(". ").append(v).append("\n");
                }
            }
        }
        if (gasite == 0) {
            sb.append("Nicio vioară nu satisface ambele condiții.");
        }
        areaRezultateViori.setText(sb.toString());
    }

    private void filtreazaTobe() {
        double pretMaxim;
        try {
            pretMaxim = Double.parseDouble(txtPretMaxTobe.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Introduceți un preț maxim valid (număr).",
                    "Eroare", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tipCautat = txtTipTobe.getText().trim();
        if (tipCautat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Introduceți tipul dorit (Acustice / Electronice).",
                    "Eroare", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Seturi de tobe cu preț <= ").append(pretMaxim)
          .append(" și tip \"").append(tipCautat).append("\":\n\n");

        int gasite = 0;
        for (Object obj : seturiTobe) {
            if (obj instanceof Tobe) {
                Tobe t = (Tobe) obj;
                if (t.getPret() <= pretMaxim && t.getTipTobe().equalsIgnoreCase(tipCautat)) {
                    sb.append(++gasite).append(". ").append(t).append("\n");
                }
            }
        }
        if (gasite == 0) {
            sb.append("Niciun set de tobe nu satisface ambele condiții.");
        }
        areaRezultateTobe.setText(sb.toString());
    }

    private void afiseazaToateViorile() {
        StringBuilder sb = new StringBuilder("Toate viorile (" + viori.size() + "):\n\n");
        for (int i = 0; i < viori.size(); i++) {
            sb.append(i + 1).append(". ").append(viori.get(i)).append("\n");
        }
        areaRezultateViori.setText(sb.toString());
    }

    private void afiseazaToateTobele() {
        StringBuilder sb = new StringBuilder("Toate seturile de tobe (" + seturiTobe.size() + "):\n\n");
        for (int i = 0; i < seturiTobe.size(); i++) {
            sb.append(i + 1).append(". ").append(seturiTobe.get(i)).append("\n");
        }
        areaRezultateTobe.setText(sb.toString());
    }
}
