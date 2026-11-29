import java.awt.BorderLayout;
import javax.swing.*;

public class wilayah {
    static void main() {
        JFrame frame = new JFrame("Border Layout");
        
        JPanel utama = new JPanel(new BorderLayout(10,10));
        utama.add(new JButton("NORTH"), BorderLayout.NORTH);
        utama.add(new JButton("SOUTH"), BorderLayout.SOUTH);
        utama.add(new JButton("WEST"), BorderLayout.WEST);
        utama.add(new JButton("EAST"), BorderLayout.EAST);
        utama.add(new JButton("CENTER"), BorderLayout.CENTER);
        utama.add(new JButton("CENTER"), BorderLayout.CENTER);

        frame.setContentPane(utama);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(wilayah::main);
    }
}
