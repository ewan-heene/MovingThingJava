
import javax.swing.*;
import java.awt.*;

public class RobotGUI {

    private Robot robot;
    private SimulationPanel simulationPanel;

    private JLabel coordinatesLabel;
    private JLabel directionLabel;

    public RobotGUI() {

        // Create the robot and simulation panel
        robot = new Robot(200, 200, "N");
        simulationPanel = new SimulationPanel(robot);

        // Create the window
        JFrame frame = new JFrame("Robot Simulation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Create the movement buttons
        JButton leftButton = new JButton("Turn Left");
        JButton rightButton = new JButton("Turn Right");
        JButton forwardButton = new JButton("Move Forward");
        JButton backButton = new JButton("Move Back");
        JButton resetButton = new JButton("Reset");

        // Create the output labels
        coordinatesLabel = new JLabel();
        directionLabel = new JLabel();

        // Create the control panel
        JPanel controls = new JPanel();

        controls.add(leftButton);
        controls.add(rightButton);
        controls.add(forwardButton);
        controls.add(backButton);
        controls.add(resetButton);

        // Create the output panel
        JPanel output = new JPanel();

        output.add(coordinatesLabel);
        output.add(directionLabel);

        // Add components to the window
        frame.add(simulationPanel, BorderLayout.CENTER);
        frame.add(controls, BorderLayout.SOUTH);
        frame.add(output, BorderLayout.NORTH);

        // Turn left
        leftButton.addActionListener(e -> {
            robot.turnLeft();
            updateDisplay();
        });

        // Turn right
        rightButton.addActionListener(e -> {
            robot.turnRight();
            updateDisplay();
        });

        // Move forward
        forwardButton.addActionListener(e -> {
            moveRobot(true);
        });

        // Move backward
        backButton.addActionListener(e -> {
            moveRobot(false);
        });

        // Reset robot
        resetButton.addActionListener(e -> {
            robot.reset();
            updateDisplay();
        });

        // Display initial values
        updateDisplay();

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Move the robot if it stays inside the boundaries
    private void moveRobot(boolean forward) {

        int newX = robot.getXPosition();
        int newY = robot.getYPosition();

        int change = forward ? 20 : -20;

        switch (robot.getDirection()) {
            case "N": newY -= change; break;
            case "S": newY += change; break;
            case "E": newX += change; break;
            case "W": newX -= change; break;
        }

        if (simulationPanel.canMoveTo(newX, newY)) {

            if (forward) {
                robot.moveForward();
            } else {
                robot.moveBack();
            }
        }

        updateDisplay();
    }

    // Update the coordinates, direction and drawing
    private void updateDisplay() {

        coordinatesLabel.setText(
            "X: " + robot.getXPosition() +
            "   Y: " + robot.getYPosition()
        );

        directionLabel.setText(
            "Direction: " + robot.getDirection()
        );

        simulationPanel.repaint();
    }
}
