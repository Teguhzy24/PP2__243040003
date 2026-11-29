import javax.swing.*;
public class index2 {
    static void tampil() {
        JFrame frame = new JFrame("index2");

        JTextField namaField = new JTextField(15);
        JButton sapaButton = new JButton("sapa");
        JLabel hasiLabel= new JLabel("Masukan Namamu, lalu tekan tombol");

        sapaButton.addActionListener(event ->{
            String nama = namaField.getText().trim();
            if(nama.isEmpty()){
                hasiLabel.setText("Nama belum di isi");
            } else {
                hasiLabel.setText("Halo, " + nama + "!");
            }
        });
         JPanel panel = new JPanel();
        panel.add(new JLabel("Nama:"));
        panel.add(namaField);
        panel.add(sapaButton);
        panel.add(hasiLabel);

        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(index2::tampil);
    }
}
