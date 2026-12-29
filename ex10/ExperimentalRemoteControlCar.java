package ex10;
public class ExperimentalRemoteControlCar implements RemoteControlCar{
int distance=0;
    @java.lang.Override
    public void drive() {
        distance+=20;
    }

    @java.lang.Override
    public int getDistanceTravelled() {
        return distance;
    }
}
