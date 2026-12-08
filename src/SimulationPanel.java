import javax.swing.*;
import java.awt.*;

public class SimulationPanel {
    private JPanel panel;


    public SimulationPanel() {
        panel = new JPanel();
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
    }

    public JPanel getPanel() {
        return panel;
    }

}
