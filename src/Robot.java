
public class Robot {

    // Private data items
    private int xPosition;
    private int yPosition;
    private String direction;
    private int homeX;
    private int homeY;

    // Constructor
    public Robot(int xPosition, int yPosition, String direction) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.direction = direction;

        // Save the starting position
        homeX = xPosition;
        homeY = yPosition;
    }

    // Turn the robot left
    public void turnLeft() {
        switch (direction) {
            case "N": direction = "W"; break;
            case "W": direction = "S"; break;
            case "S": direction = "E"; break;
            case "E": direction = "N"; break;
        }
    }

    // Turn the robot right
    public void turnRight() {
        switch (direction) {
            case "N": direction = "E"; break;
            case "E": direction = "S"; break;
            case "S": direction = "W"; break;
            case "W": direction = "N"; break;
        }
    }

    // Move forward in the current direction
    public void moveForward() {
        switch (direction) {
            case "N": yPosition -= 20; break;
            case "S": yPosition += 20; break;
            case "E": xPosition += 20; break;
            case "W": xPosition -= 20; break;
        }
    }

    // Move backward in the opposite direction
    public void moveBack() {
        switch (direction) {
            case "N": yPosition += 20; break;
            case "S": yPosition -= 20; break;
            case "E": xPosition -= 20; break;
            case "W": xPosition += 20; break;
        }
    }

    // Return the robot to its starting position
    public void reset() {
        xPosition = homeX;
        yPosition = homeY;
        direction = "N";
    }

    // Getters and setters
    public int getXPosition() {
        return xPosition;
    }

    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    public int getYPosition() {
        return yPosition;
    }

    public void setYPosition(int yPosition) {
        this.yPosition = yPosition;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public int getHomeX() {
        return homeX;
    }

    public void setHomeX(int homeX) {
        this.homeX = homeX;
    }

    public int getHomeY() {
        return homeY;
    }

    public void setHomeY(int homeY) {
        this.homeY = homeY;
    }
}
