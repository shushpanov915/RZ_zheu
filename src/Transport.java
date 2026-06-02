public class Transport {

    private String name;
    private int speed;
    private boolean broken;
    private int repairTime;

    public Transport(String name, int speed) {
        this.name = name;
        this.speed = speed;
        this.broken = false;
        this.repairTime = 0;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isBroken() {
        return broken;
    }

    public void breakTransport() {
        broken = true;
        repairTime = 3;
    }

    public void stepRepair() {

        if (broken) {

            repairTime--;

            if (repairTime <= 0) {
                broken = false;
            }
        }
    }
}