import javax.swing.*;
public class index {
    static void main() {
        JFrame frame = new JFrame("Jendela Pertamaku");
        frame.add(new JLabel("Halo,Swing!", JLabel.CENTER));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(index::main);
    }
}
