package se.jensen.meiying.oop;

// Car-klass

public class Car {
    private int speed = 0;
    private boolean started = false;

    public void start() {
        started = true;
    }

    public void accelerate(int acceleration) {
        if (started == true) {
            speed += acceleration;
            System.out.println("Current speed: " + speed);
        } else {
            System.out.println("Bilen måste startas först");
        }
    }

    public int getSpeed() {
        return speed;
    }

    public void stop() {
        // started = false;
        // speed = 0;

        boolean isMoving = isMoving();
        if (isMoving) {
            speed = 0;
            started = false;
            System.out.println("Car has stopped now.");
        } else {
            System.out.println("Car has already stopped.");
        }
    }

    private boolean isMoving() {
        if (speed > 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        int speed = car.getSpeed();
        System.out.println("Original speed: " + speed);

        car.start();
        boolean carStarted = car.started;
        System.out.println("Cart started: " + carStarted);
        car.accelerate(200);
        car.accelerate(200);
        car.accelerate(100);

        car.stop();
    }

}
