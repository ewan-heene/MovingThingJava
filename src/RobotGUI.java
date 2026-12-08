import javax.swing.*;
import java.awt.*;


public class RobotGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("My Window");
            frame.setSize(400, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.setLayout(null);

            JPanel panel = new SimulationPanel().getPanel();
            frame.add(panel);
            panel.setBounds(0, 0, 400, 400);

            
        });
    }
}

