import java.util.ArrayList;
import java.util.Random;

public class Brigade {

    private String name;
    private String type;
    private boolean canUseTool;
    private Transport transport;
    private String state;

    public Brigade(String name, String type, boolean canUseTool) {
        this.name = name;
        this.type = type;
        this.canUseTool = canUseTool;
        this.state = "ожидает";
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getState() {
        return state;
    }

    public Transport getTransport() {
        return transport;
    }

    public void setTransport(Transport transport) {
        this.transport = transport;
    }

    public int getSpeed() {

        if (transport != null && !transport.isBroken()) {
            return transport.getSpeed();
        }
        return 5;
    }

    public boolean canRepair(Equipment equipment) {

        if (!type.equals(equipment.getType())) {
            return false;
        }

        if (equipment.isNeedTool() && !canUseTool) {
            return false;
        }

        if (equipment.isNeedTool() && transport == null) {
            return false;
        }

        return true;
    }

    public int repair(House house, Equipment equipment, ArrayList<Transport> freeTransport) {

        state = "едет";

        int road = house.getDistance() / getSpeed();

        state = "ремонтирует";

        int repairTime = 2;

        state = "возвращается";

        int back = house.getDistance() / getSpeed();

        int fullTime = road + repairTime + back;

        equipment.repair();

        Random random = new Random();

        if (transport != null) {

            int value = random.nextInt(100);

            if (value < 20) {

                transport.breakTransport();

                freeTransport.add(transport);

                transport = null;
            }
        }

        if (transport == null && freeTransport.size() > 0) {

            if (!freeTransport.get(0).isBroken()) {

                transport = freeTransport.get(0);

                freeTransport.remove(0);
            }
        }

        state = "ожидает";

        return fullTime;
    }
}