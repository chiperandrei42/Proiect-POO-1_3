
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class InterfataGrafica extends JFrame {

    private ArrayList<Object> instrumente;

    private JTextField campPret;
    private JTextField campBrand;
    private JTextArea rezultate;

    public InterfataGrafica(ArrayList<Object> instrumente) {

        this.instrumente = instrumente;

        setTitle("Instrumente muzicale");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));


        JPanel panou = new JPanel(new GridLayout(2, 2, 10, 10));

        campPret = new JTextField();
        campBrand = new JTextField();

        panou.add(new JLabel("Introduceti pretul minim:"));
        panou.add(campPret);

        panou.add(new JLabel("Introduceti brandul:"));
        panou.add(campBrand);

        add(panou, BorderLayout.NORTH);


        JPanel panouButoane = new JPanel();

        JButton butonPret = new JButton("Filtrare dupa pret");
        JButton butonBrand = new JButton("Filtrare dupa brand");

        panouButoane.add(butonPret);
        panouButoane.add(butonBrand);


        rezultate = new JTextArea();
        rezultate.setEditable(false);
        rezultate.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(rezultate);

        add(scroll, BorderLayout.CENTER);
        add(panouButoane, BorderLayout.SOUTH);


        butonPret.addActionListener(e -> {

            try {

                double pret = Double.parseDouble(campPret.getText());

                String rezultat = Main.filtrareDupaPret(instrumente, pret);

                rezultate.setText(rezultat);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Introduceti un pret valid!");
            }
        });


        butonBrand.addActionListener(e -> {

            String brand = campBrand.getText().trim();

            if (brand.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Introduceti un brand!");

            } else {

                String rezultat = Main.filtrareDupaBrand(instrumente, brand);

                rezultate.setText(rezultat);
            }
        });


        setVisible(true);
    }
}
