
import javax.swing.*;
import java.awt.*;

public class SimulationPanel extends JPanel {

    private Robot robot;

    // Robot drawing size
    private final int robotSize = 20;

    public SimulationPanel(Robot robot) {
        this.robot = robot;

        setPreferredSize(new Dimension(400, 400));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    // The robot
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int x = robot.getXPosition();
        int y = robot.getYPosition();

        // The robot body
        g.setColor(Color.BLUE);
        g.fillOval(x - robotSize / 2, y - robotSize / 2,
                robotSize, robotSize);

        // The direction indicator
        g.setColor(Color.RED);

        int endX = x;
        int endY = y;

        switch (robot.getDirection()) {
            case "N": endY -= 15; break;
            case "S": endY += 15; break;
            case "E": endX += 15; break;
            case "W": endX -= 15; break;
        }

        g.drawLine(x, y, endX, endY);
    }

    // Get panel boundaries
    public int getTopLeftX() {
        return 0;
    }

    public int getTopLeftY() {
        return 0;
    }

    public int getTopRightX() {
        return getWidth() - 1;
    }

    public int getTopRightY() {
        return 0;
    }

    public int getBottomLeftX() {
        return 0;
    }

    public int getBottomLeftY() {
        return getHeight() - 1;
    }

    public int getBottomRightX() {
        return getWidth() - 1;
    }

    public int getBottomRightY() {
        return getHeight() - 1;
    }

    // Check if position is inside the panel
    public boolean canMoveTo(int x, int y) {
        int radius = robotSize / 2;

        return x - radius >= 0 &&
               y - radius >= 0 &&
               x + radius < getWidth() &&
               y + radius < getHeight();
    }
}
