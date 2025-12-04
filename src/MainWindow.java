import javax.swing.*;

    public class MainWindow {
        public static void main(String[] args) {
            JFrame frame = new JFrame("Meine GUI");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);

            JLabel label = new JLabel("Hallo Welt!", SwingConstants.CENTER);
            frame.add(label);

            frame.setVisible(true);
        }
    }

