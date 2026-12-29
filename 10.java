public interface RemoteControlCar{
    public void drive();

    public int getDistanceTravelled();
}


public class ExperimentalRemoteControlCar implements RemoteControlCar {
private int distance;
    public void drive() {
        throw new UnsupportedOperationException("Please implement the ExperimentalRemoteControlCar.drive() method");
    }

    public int getDistanceTravelled() {
        throw new UnsupportedOperationException("Please implement the ExperimentalRemoteControlCar.getDistanceTravelled() method");
    }
}

public class ProductionRemoteControlCar implements RemoteControlCar{

}
