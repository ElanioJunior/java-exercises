package ex10;
class ProductionRemoteControlCar implements RemoteControlCar, Comparable<ProductionRemoteControlCar> {
int distance=0;
int numberOfVictories=0;

    @Override
    public int compareTo(ProductionRemoteControlCar o) {
        return o.numberOfVictories-this.numberOfVictories;
    }

    @Override
    public void drive() {
        distance+=10;
    }

    @Override
    public int getDistanceTravelled() {
        return distance;
    }

    public int getNumberOfVictories() {
        return numberOfVictories;
    }

    public void setNumberOfVictories(int numberOfVictories) {
        this.numberOfVictories=numberOfVictories;
    }
}
