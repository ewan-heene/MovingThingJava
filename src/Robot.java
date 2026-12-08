public class Robot {


    // the private data items
    private int xPosition;
    private int yPosition;
    private String direction;
    private int homeX;
    private int homeY;


    //constructor
    public Robot(int xPosition, int yPosition, String direction, int homeX, int homeY) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.direction = direction;
        this.homeX = xPosition;
        this.homeY = yPosition;
    }


    //left
    public void turnLeft() {

    }

    //right
    public void turnRight() {

    }

    //move / move forward
    public void moveForward() {

    }

    //reset / return home
    public void reset() {
        xPosition = homeX;
        yPosition = homeY;
    }


    //getters & setters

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

    public int getHomeY() {
        return homeY;
    }
}
