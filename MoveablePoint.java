class Point {
    private float x;
    private float y;

    public Point() {
    }

    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(float newX) {
        this.x = newX;
    }

    public void setY(float newY) {
        this.y = newY;
    }

    public void setXY(float x, float y){
        this.x = x;
        this.y = y;
    }

    public float[] getXY() {
        return new float[]{x, y};
    }

    @Override
    public String toString() {
        return "(" + getX() + ", " + getY() + ")"; 
    }
}

public class MoveablePoint extends Point {
    private float xSpeed;
    private float ySpeed;

    public MoveablePoint() {
    }

    public MoveablePoint(float xSpeed, float ySpeed) {
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    public MoveablePoint(float x, float y, float xSpeed, float ySpeed) {
        super(x, y);
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    public float getXSpeed() {
        return xSpeed;
    }

    public float getYSpeed() {
        return ySpeed;
    }

    public void setXSpeed(float newXSpeed) {
        this.xSpeed = newXSpeed;
    }

    public void setYSpeed(float newYSpeed) {
        this.ySpeed = newYSpeed;
    }

    public float[] getSpeed() {
        return new float[] {xSpeed, ySpeed};
    }

    public void setSpeed(float xSpeed, float ySpeed) {
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public String toString() {
        return "(" + getX() + ", " + getY() + "), speed = ("
                + xSpeed + ", " + ySpeed + ")";
    }

    public MoveablePoint move() {
        setXY(getX() + xSpeed, getY() + ySpeed);
        return this;
    }
}

class Main {
    public static void main (String[] args) {
        System.out.println("===== TEST POINT =====");
        Point p1 = new Point();
        System.out.println("p1 = " + p1);

        Point p2 = new Point(2.5f, 3.5f);
        System.out.println("p2 = " + p2);

        p2.setX(10);
        p2.setY(20);
        System.out.println("Sau setX(), setY(): " + p2);

        p2.setXY(5, 6);
        System.out.println("Sau setXY(): " + p2);

        float[] point = p2.getXY();
        System.out.println("getXY(): (" + point[0] + ", " + point[1] + ")");



        System.out.println("\n===== TEST MOVEABLEPOINT =====");
        MoveablePoint mp1 = new MoveablePoint();
        System.out.println("mp1 = " + mp1);

        MoveablePoint mp2 = new MoveablePoint(1, 2);
        System.out.println("mp2 = " + mp2);

        MoveablePoint mp3 = new MoveablePoint(3, 4, 1, 2);
        System.out.println("mp3 = " + mp3);

        mp3.setSpeed(5, 6);
        System.out.println("Sau setSpeed(): " + mp3);

        float[] speed = mp3.getSpeed();
        System.out.println("getSpeed(): (" + speed[0] + ", " + speed[1] + ")");

        mp3.move();
        System.out.println("Sau move(): " + mp3);
    }
}