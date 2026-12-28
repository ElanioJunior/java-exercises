public class JedliksToyCar {
    private int battery=100;
    private int meters=0;

    public static JedliksToyCar buy() {
        return new JedliksToyCar();
        }

    public String distanceDisplay() {
        return "Driven" + " " + meters + " meters";
    }

    public String batteryDisplay() {
        switch (battery) {
            case 0:return "Battery empty";
            default: return "Battery at " + battery + "%";
        }
    }

    public void drive() {
        if (battery>0){
        meters+=20;
        battery--;
        }
    }
}